package objects;

import pt.iscte.poo.utils.Point2D;

public class Grass extends StaticObject {
    
    // construtor: cria a relva na posicao dada
    public Grass(Point2D position) {
        super(position);
    }

    // nome da imagem usada para desenhar o objeto
    @Override
    public String getName() {
        return "grass";
    }
}
