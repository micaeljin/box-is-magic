package objects;

import pt.iscte.poo.utils.Point2D;

public class WordMove extends PropertyWord{
    // construtor: cria a palavra na posicao p
    public WordMove(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "word-move";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override 
    public int getLayer() {
        return 2;
    }

    // propriedade que esta palavra ativa numa regra (MOVE)
    @Override 
    public Property getProperty() {
        return Property.MOVE;
    }
}
