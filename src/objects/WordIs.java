package objects;

import pt.iscte.poo.utils.Point2D;

public class WordIs extends WordObject {
    // construtor: cria a palavra na posicao p
    public WordIs(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "word-is";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override 
    public int getLayer() {
        return 2;
    }
}
