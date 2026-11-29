package objects;

import pt.iscte.poo.utils.Point2D;

public class WordBox extends WordObject {
    // construtor: cria a palavra na posicao p
    public WordBox(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "word-box";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override 
    public int getLayer() {
        return 2;
    }
}
