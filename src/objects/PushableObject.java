package objects;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class PushableObject extends MovableObject implements Pushable {

    // construtor: cria o objeto empurravel na posicao p
    PushableObject(Point2D p) {
        super(p);
    }

    // por omissao, objetos empurraveis nao podem ser atravessados
    @Override 
    public boolean isTransposable() {
        return false;
    }

    // ser empurrado e o mesmo que mover-se na direcao d
    @Override 
    public boolean push(Direction d, GameObject pusher) {
        return move(d);
    }

    // por omissao, pode ser empurrado por qualquer objeto
    @Override
    public boolean canBePushedBy(GameObject pusher) {
        return true;
    }

    // camada de desenho comum a todos os objetos empurraveis (numeros maiores ficam por cima)
    @Override
    public int getLayer() {
        return 2;
    }
}
