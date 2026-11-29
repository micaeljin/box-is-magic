package objects;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;

public abstract class MovableObject extends GameObject {

    // construtor: cria o objeto movel na posicao dada
    public MovableObject(Point2D position) {
        super(position);
    }

    // tenta mover o objeto na direcao d, empurrando o que estiver a frente; devolve true se se mexeu
    public boolean move(Direction d) {
        Point2D dest = getPosition().plus(d.asVector());
        Room r = GameEngine.getInstance().getCurrentRoom();

        for (GameObject o: r.getObjectsAt(dest)) {
            if (o instanceof Pushable && ((Pushable) o).canBePushedBy(this)) {
                if (!((Pushable) o).push(d, this)) {
                    return false;
                }
            } else if (!o.isTransposable()) {
                return false;
            }
        }
        
        setPosition(dest);

        for (GameObject o: r.getObjectsAt(dest)) {
            if (o != this && o instanceof Interactable) {
                ((Interactable) o).interact(this);
            }
        }
        
        return true;
    }
}