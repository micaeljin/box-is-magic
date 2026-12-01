package objects;

import pt.iscte.poo.utils.Point2D;

public class WordStop extends PropertyWord{
    // construtor: cria a palavra na posicao p
    public WordStop(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "word-stop";
    }

    // propriedade que esta palavra ativa numa regra (STOP)
    @Override 
    public Property getProperty() {
        return Property.STOP;
    }
}
