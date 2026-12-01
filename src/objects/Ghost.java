package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Ghost extends NonPlayableCharacter implements Interactable {

    // construtor: cria o fantasma na posicao dada, virado para a direcao dada
    public Ghost(Point2D position, Direction direction) {
        super(position, direction);
    }

    // nome da imagem conforme a direcao para onde o fantasma esta virado
    @Override
    public String getName() {
        switch (getDirection()) {
            case UP: return "ghost-u";
            case DOWN: return "ghost-d";
            case LEFT: return "ghost-l";
            default: return "ghost-r";
        }
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override
    public int getLayer() {
        return 3;
    }

    // o fantasma move-se sempre na direcao oposta a do jogador
    @Override
    public void onPlayerMoved(Direction d) {
        move(d.opposite());
    }

    // o fantasma atravessa paredes, alem de tudo o que for transponivel
    @Override
    public boolean canPassThrough(GameObject o) {
        return o instanceof Wall || super.canPassThrough(o);
    }

    // move o fantasma e mata o jogador se ficar em cima dele ou da bandeira
    @Override
    public boolean move(Direction d) {
        boolean moved = super.move(d);
        Room r = GameEngine.getInstance().getCurrentRoom();
        if (moved && r.getObjects().contains(this)) {
            for (GameObject o : r.getObjectsAt(getPosition())) {
                if (o instanceof PlayableCharacter || o instanceof Flag) {
                    GameEngine.getInstance().getPlayer().destroy();
                    break;
                }
            }
        }
        return moved;
    }

    // o jogador que entra na posicao do fantasma morre
    @Override
    public void interact(GameObject other) {
        if (other instanceof PlayableCharacter) {
            other.destroy();
        }
    }
}