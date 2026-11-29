package objects;
import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class GameObject implements ImageTile {
    private Point2D position;

    // construtor: guarda a posicao inicial do objeto
    public GameObject(Point2D position) {
        this.position = position;
    }

    // muda a posicao do objeto
    public void setPosition(Point2D position) {
        this.position = position;
    }

    // devolve a posicao do objeto
    @Override 
    public Point2D getPosition() {
        return position;
    }

    // por omissao, os objetos podem ser atravessados
    public boolean isTransposable() {
        return true;
    }

    // por omissao, o objeto que cai num buraco desaparece
    public void fallInto(Hole hole) {
        GameEngine.getInstance().getCurrentRoom().removeObject(this);
    }

    // por omissao, o objeto destruido e removido do nivel
    public void destroy() {
        GameEngine.getInstance().getCurrentRoom().removeObject(this);
    }
}
