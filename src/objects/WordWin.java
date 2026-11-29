package objects;

import pt.iscte.poo.utils.Point2D;

public class WordWin extends PropertyWord{
    // construtor: cria a palavra na posicao p
    public WordWin(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "word-win";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override 
    public int getLayer() {
        return 2;
    }

    // propriedade que esta palavra ativa numa regra (WIN)
    @Override 
    public Property getProperty() {
        return Property.WIN;
    }
}
