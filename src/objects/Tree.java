package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Tree extends StaticObject {
    public Tree(Point2D position) {
        super(position);
    }

    @Override 
    public String getName() {
        return "tree";
    }

    @Override 
    public boolean isTransposable() {
        return false;
    }

    @Override 
    public void destroy() {
        GameEngine.getInstance().getCurrentRoom().removeObject(this);
    }
}
