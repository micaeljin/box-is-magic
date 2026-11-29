package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class PropertyWord extends WordObject {
    // construtor: cria a palavra de propriedade na posicao p
    public PropertyWord(Point2D p) {
        super(p);
    }

    // propriedade que esta palavra ativa numa regra
    public abstract Property getProperty();
}
