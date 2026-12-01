package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import objects.Baba;
import objects.NonPlayableCharacter;
import objects.GameObject;
import objects.Tickable;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {

    private static GameEngine INSTANCE = new GameEngine();
    private static final String ROOMS_DIRECTORY = "rooms";

    private Room currentRoom;
    private int lastTickProcessed = 0;

    private int total = 0;
    private int moves = 0;
    private int n = 100;

    private boolean restartRequested = false;
    private boolean nextLevelRequested = false;
    private boolean gameOver = false;

    private RuleManager rules = new RuleManager();
    private HighScores highscores = new HighScores("src/pt/iscte/poo/game/highscores.txt");
    private double startTime;

    // construtor: carrega os highscores e o primeiro nivel
    private GameEngine() {
        highscores.load();
        loadRoom();
        startTime =  ImageGUI.getInstance().getTicks();
    }

	// devolve a unica instancia do GameEngine (singleton)
	public static GameEngine getInstance() {
		return INSTANCE;
	}

    // devolve o nivel (sala) que esta a ser jogado
    public Room getCurrentRoom() {
        return currentRoom; 
    }

    // devolve o gestor das regras ativas (MOVE, STOP, WIN)
    public RuleManager getRules() {
        return rules;
    }

    // le o ficheiro do nivel n e mostra-o na janela; termina o jogo se o nivel for invalido
    private void loadRoom() {
        File f = new File(ROOMS_DIRECTORY + "/room" + n + ".txt");
        if (!f.exists()) {
            invalidLevel("o ficheiro " + f.getName() + " nao existe");
            return;
        }

        try {
            currentRoom = Room.readRoom(f);
            ImageGUI.getInstance().clearImages();
            ImageGUI.getInstance().addImages(currentRoom.getObjects());
            moves = 0;
            rules.update(currentRoom);
            updateStatus();
        } catch (IOException | NumberFormatException e) {
            invalidLevel(e.getMessage());
            n++;
            loadRoom();
        }
    }

    // pede para reiniciar o nivel atual (feito no fim do proximo update)
    public void requestRestart() {
        restartRequested = true;
    }

    // pede para passar ao nivel seguinte (feito no fim do proximo update)
    public void requestNextLevel() {
        nextLevelRequested = true;
    }

    // atualiza a barra de estado com o nivel, os movimentos e o tempo
    public void updateStatus() {
        double time = (ImageGUI.getInstance().getTicks() - startTime) * 0.5;
        ImageGUI.getInstance().setStatusMessage("Level: " + n + " | Movimentos: " + moves + " | Total: " + total + " | Time: " + time + "s" + " | R: reiniciar");
    }

    // fim do jogo (ultimo nivel ganho): guarda o score e mostra os highscores
    public void endGame() {
        gameOver = true;
        double endTime = (ImageGUI.getInstance().getTicks() - startTime) * 0.5;
        highscores.add(new Score(total, endTime));
        ImageGUI.getInstance().showMessage("Ganhaste o jogo!", "Moves: " + total + " Time: " + endTime + "\n\n" + highscores.showHighScores());
        highscores.save();
    }

    // mostra o erro do nivel invalido e fecha o programa
    private void invalidLevel(String message) {
        gameOver = true;
        System.err.println("Nivel invalido (room" + n + ".txt): " + message);
        ImageGUI.getInstance().showMessage("Nivel invalido", message);
        System.exit(1);
    }

    // chamado pelo ImageGUI em cada tecla e em cada tick: trata a tecla, os ticks, o restart e a mudanca de nivel
    @Override
    public void update(Observed source) {

        if (ImageGUI.getInstance().wasKeyPressed() && !gameOver) {
            int k = ImageGUI.getInstance().keyPressed();

            if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_UP || k == KeyEvent.VK_DOWN) {
                Direction d = Direction.directionFor(k);

                if (getPlayer().move(d)) {
                    for (GameObject o: new ArrayList<>(currentRoom.getObjects())) {
                        if (o instanceof NonPlayableCharacter && currentRoom.getObjects().contains(o)) {
                            ((NonPlayableCharacter) o).onPlayerMoved(d);
                        }
                    }
                    
                    total += 1;
                    moves += 1;
                    
                    rules.update(currentRoom);
                    if (rules.hasConflict()) {
                        requestRestart();
                    }

                    updateStatus();
                }
            } else if (k == KeyEvent.VK_R) {
                requestRestart();
            }
        }

        if (currentRoom != null && !gameOver) {
            int t = ImageGUI.getInstance().getTicks();
            while (lastTickProcessed < t) {
                processTick();
            }
        }

        if (restartRequested) {
            restartRequested = false;
            loadRoom();
        }

        if (nextLevelRequested) {
            nextLevelRequested = false;
            n++;

            if (new File(ROOMS_DIRECTORY + "/room" + n + ".txt").exists()) {
                loadRoom();
            } else {
                endGame();
            }
        }

        ImageGUI.getInstance().update();
    }

    // processa um tick: avanca os objetos Tickable (ex: bomba) e volta a verificar as regras
    private void processTick() {
        lastTickProcessed++;

        for (GameObject o: new ArrayList<>(currentRoom.getObjects())) {
            if (o instanceof Tickable) {
                ((Tickable) o).tick();
            }
        }

        rules.update(currentRoom);
        if (rules.hasConflict()) {
            requestRestart();
        }

        updateStatus();
    }

    // devolve a baba do nivel atual (ou null se nao houver nivel carregado)
    public Baba getPlayer() {
        return currentRoom == null ? null : currentRoom.getPlayer();
    }
}
