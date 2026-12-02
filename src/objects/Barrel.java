package objects;

import pt.iscte.poo.utils.Point2D;

public class Barrel extends PushableObject {
    public Barrel(Point2D position) {
        super(position);
    }

    @Override 
    public String getName() {
        return "barrel";
    }
}
