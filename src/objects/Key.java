package objects;

import pt.iscte.poo.utils.Point2D;

public class Key extends PushableObject{

    // construtor: cria a key na posicao p
    public Key(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override
    public String getName() {
        return "key";
    }

    @Override 
    public boolean canPassThrough(GameObject o) {
        return o instanceof Door || super.canPassThrough(o);
    }
}
