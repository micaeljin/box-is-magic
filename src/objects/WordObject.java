package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class WordObject extends PushableObject {
    // construtor: cria a palavra na posicao p
    public WordObject(Point2D p) {
        super(p);
    }

    // uma palavra nao pode ser empurrada por outra palavra
    @Override 
    public boolean canBePushedBy(GameObject pusher) {
        return !(pusher instanceof WordObject);
    }
}
