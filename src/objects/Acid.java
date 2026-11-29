package objects;
import objects.Pushable;
import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Acid extends PushableObject implements Interactable {
    
    public Acid(Point2D p) {
        super(p);
    }

    @Override 
    public String getName() {
        return "acid";
    }

    @Override 
    public int getLayer() {
        return 2;
    }

    @Override 
    public boolean isTransposable() {
        return true;
    }

    @Override
    public boolean canBePushedBy(GameObject pusher) {
        return !(pusher instanceof GameCharacter || pusher instanceof Rock);
    }

    @Override 
    public void interact(GameObject other) {
        if (other instanceof Rock || other instanceof GameCharacter) {
            other.destroy();
        }
    }
}
