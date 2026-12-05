package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

public class Portal extends StaticObject implements Interactable {

    // construtor: cria o portal na posicao dada
    public Portal(Point2D position) {
        super(position);
    }

    // nome da imagem usada para desenhar o objeto
    @Override
    public String getName() {
        return "portal";
    }

    // procura o outro portal da sala (null se nao houver)
    private Portal getOtherPortal() {
        Room r = GameEngine.getInstance().getCurrentRoom();
        for (GameObject o : r.getObjects()) {
            if (o instanceof Portal && o != this) {
                return (Portal) o;
            }
        }
        return null;
    }

    // quando o jogador entra no portal, passa para a posicao do outro portal
    @Override
    public void interact(GameObject other) {
        if (!(other instanceof PlayableCharacter)) {
            return;
        }
        Portal exit = getOtherPortal();
        if (exit == null) {
            return;
        }

        MovableObject m = (MovableObject) other;
        Room r = GameEngine.getInstance().getCurrentRoom();
        for (GameObject o : r.getObjectsAt(exit.getPosition())) {
            if (o != exit && !m.canPassThrough(o)) {
                return;
            }
        }

        other.setPosition(exit.getPosition());
    }
}