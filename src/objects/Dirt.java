package objects;

import pt.iscte.poo.utils.Point2D;

public class Dirt extends StaticObject {

    // construtor: cria o chao na posicao dada
    public Dirt(Point2D position) {
        super(position);
    }

    // nome da imagem usada para desenhar o objeto
    @Override
    public String getName() {
        return "dirt";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override
    public int getLayer() {
        return 0;
    }
}
