package pt.iscte.poo.game;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import objects.Baba;
import objects.Barrel;
import objects.Dirt;
import objects.Door;
import objects.Key;
import objects.GameObject;
import objects.Ghost;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

import java.util.Scanner;

import objects.GameCharacter;
import objects.Grass;
import objects.Wall;
import objects.CrackedWall;
import objects.Hole;
import objects.MovableObject;
import objects.Portal;
import objects.Rock;
import objects.Tree;
import objects.Flag;
import objects.Box;
import objects.Bomb;
import objects.WordBox;
import objects.WordIs;
import objects.WordMove;
import objects.WordStop;
import objects.WordWin;
import objects.Acid;

public class Room {

    private List<GameObject> objects;
    private String roomName;
    private Baba player;
    private int width;
    private int height;

    // construtor: cria uma sala vazia
    public Room() {
        objects = new ArrayList<>();
    }

    // guarda o nome da sala (nome do ficheiro)
    private void setName(String name) {
        roomName = name;
    }

    // devolve o nome da sala
    public String getName() {
        return roomName;
    }

    // indica se a posicao p esta dentro dos limites da grelha de jogo
    public boolean isInside(Point2D p) {
        return p.getX() >= 0 && p.getX() < width && p.getY() >= 0 && p.getY() < height;
    }

    // adiciona um objeto a sala (sem o mostrar na janela)
    public void addObject(GameObject obj) {
        objects.add(obj);
    }

    // adiciona um objeto a sala e mostra-o na janela
    public void addToGame(GameObject obj) {
        objects.add(obj);
        ImageGUI.getInstance().addImage(obj);
    }

    // remove um objeto da sala e da janela
    public void removeObject(GameObject obj) {
        objects.remove(obj);
        ImageGUI.getInstance().removeImage(obj);
    }

    // devolve todos os objetos da sala
    public List<GameObject> getObjects() {
        return objects;
    }

    // devolve os objetos que estao numa posicao
    public List<GameObject> getObjectsAt(Point2D position) {
        List<GameObject> res = new ArrayList<>();
        for (GameObject ob: objects) {
            if (ob.getPosition().equals(position)) {
                    res.add(ob);
                }
        }
        return res;
    }

    // cria o objeto estatico correspondente a um caracter do mapa (null se nao houver)
    private static GameObject createStaticObject(char c, Point2D p) {
        if (c == 'X') {
            return new Wall(p);
        } else if (c == 'x') {
            return new CrackedWall(p);
        } else if (c == 'g') {
            return new Grass(p);
        } else if (c == 'H') {
              return new Hole(p);
        } else if (c == 'T') {
              return new Tree(p);
        } else if (c == 'D') {
              return new Door(p);
        } else if (c == 'P') {
            return new Portal(p);
        } else {
            return null;
        }
    }

    // cria o objeto movel correspondente a um nome do ficheiro (null se nao existir)
    private static GameObject createMovableObject(String s, Point2D p) {
        if (s.equals("rock")) {
            return new Rock(p);
        } else if (s.equals("flag")) {
            return new Flag(p);
        } else if (s.equals("box")) {
            return new Box(p);
        } else if (s.equals("bomb")) {
            return new Bomb(p);
        } else if (s.equals("barrel")) {
            return new Barrel(p);
        } else if (s.equals("wordIs")) {
            return new WordIs(p);
        } else if (s.equals("wordBox")) {
            return new WordBox(p);
        } else if (s.equals("wordStop")) {
            return new WordStop(p);
        } else if (s.equals("wordMove")) {
            return new WordMove(p);
        } else if (s.equals("wordWin")) {
            return new WordWin(p);
        } else if (s.equals("acid")) {
            return new Acid(p);
        } else if (s.equals("key")) {
            return new Key(p);
        } else {
            return null;
        }
    }
    
    // cria a personagem correspondente a um nome do ficheiro, virada para d (null se nao existir)
    private static GameCharacter createCharacter(String s, Point2D p, Direction d) {
        if (s.equals("baba")) {
            return new Baba(p, d);
        } else if (s.equals("ghost")) {
            return new Ghost(p, d);
        } else {
            return null;
        }
    }

    // le um ficheiro de nivel e cria a sala; lanca excecao se o formato for invalido
    public static Room readRoom(File f) throws IOException, NumberFormatException {
        Room r = new Room();
        r.setName(f.getName());
        Scanner sc = null; 

        try {
            sc = new Scanner(f);
            if (!sc.hasNextLine()) {
                throw new IOException("ficheiro vazio");
            }

            // tem de ter exatamente 2 valores separados por virgula: colunas,linhas
            String[] parts = sc.nextLine().trim().split(",");
            if (parts.length != 2) {
                throw new IOException("linha das dimensoes invalida");
            }
            
            // o 1o valor e o numero de colunas (largura) e o 2o o numero de linhas (altura)
            // parseInt lanca NumberFormatException se nao forem numeros
            int rows = Integer.parseInt(parts[1].trim());
            int cols = Integer.parseInt(parts[0].trim());
            
            // o mapa tem de ter pelo menos 1 linha e 1 coluna
            if (rows <= 0 || cols <= 0) {
                throw new IOException("dimensoes invalidas");
            }
            r.width = cols;
            r.height = rows;

            // criar objetos estaticos
            for (int y = 0; y < rows; y++) {

                // o ficheiro acabou antes de ler todas as linhas do mapa
                if (!sc.hasNextLine()) {
                    throw new IOException("o mapa tem menos de " + rows + " linhas");
                }
                
                String line = sc.nextLine();
                int x = 0;

                // cada caracter da linha corresponde a uma coluna x
                for (char c: line.toCharArray()) {
                    Point2D p = new Point2D(x, y);
                    r.addObject(new Dirt(p));
                    GameObject object = createStaticObject(c, p);

                    // so o espaco pode nao ter objeto; qualquer outro caracter desconhecido e erro
                    if (object == null && c != ' ') {
                        throw new IOException("caracter desconhecido '" + c + "' em (" + x + "," + y + ")");
                    }
                    x++;

                    if (object != null) {
                        r.addObject(object);
                    }
                }

                // no fim da linha, x e o numero de caracteres lidos: tem de ser igual a cols
                if (x != cols) {
                    throw new IOException("a linha " + y + " tem " + x + " colunas em vez de " + cols);
                }
            }

            // criar objetos moveis 
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                
                if (line.isEmpty()) continue;
                
                parts = line.split(",");
                String name = parts[0].trim();

                // as personagens tem 4 campos (tem direcao), os outros objetos tem 3
                if (parts.length != 3 && parts.length != 4) {
                    throw new IOException("numero de campos errado em " + line);
                }

                // coordenadas do objeto (NumberFormatException se nao forem numeros)
                int x = Integer.parseInt(parts[1].trim());
                int y = Integer.parseInt(parts[2].trim());

                if (x < 0 || x >= cols || y < 0 || y >= rows) {
                    throw new IOException("posicao (" + x + "," + y + ") fora do mapa");
                }

                // nao pode haver nada nao transponivel nessa posicao (paredes ou outros objetos ja colocados)
                Point2D p = new Point2D(x, y);
                for (GameObject o : r.getObjectsAt(p)) {
                    if (o instanceof Wall) {
                        throw new IOException("objeto em cima de uma parede em " + line);
                    } else if (o instanceof MovableObject) {
                        throw new IOException("posicao ocupada em " + line);
                    }
                }

                GameObject object;
                if (parts.length == 4) {
                    // converter a letra da direcao (u/d/l/r) numa Direction
                    Direction dir;
                    try {
                        dir = GameCharacter.directionFromLetter(parts[3]);
                    } catch (IllegalArgumentException e) {
                        throw new IOException("direcao desconhecida: " + line);
                    }
                    object = createCharacter(name, p, dir);
                } else {
                    object = createMovableObject(name, p);
                }

                // nome desconhecido, ou personagem sem direcao / objeto com direcao
                if (object == null) {
                    throw new IOException("objeto desconhecido ou numero de campos errado: " + line);
                }

                // so pode existir uma baba por nivel
                if (object instanceof Baba) {
                    if (r.player != null) {
                        throw new IOException("o nivel tem mais do que uma baba");
                    }
                    r.player = (Baba) object;
                }
                r.addObject(object);
            }

            int portals = 0;
            for (GameObject o : r.objects) {
                if (o instanceof Portal) portals++;
            }
            if (portals != 0 && portals != 2) {
                throw new IOException("o nivel tem " + portals + " portais (tem de ter 0 ou 2)");
            }
            
            // um nivel sem baba nao pode ser jogado
            if (r.player == null) {
                throw new IOException("o nivel nao tem baba");
            }

        } finally {
            if (sc != null) {
                sc.close();
            }
        }

        return r;
    }

    // devolve a baba da sala
    public Baba getPlayer() {
        return player;
    }
}