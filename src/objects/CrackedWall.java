package objects;

import pt.iscte.poo.utils.Point2D;

public class CrackedWall extends StaticObject {
    
    // construtor: cria a parede rachada na posicao dada
    public CrackedWall(Point2D position) {
        super(position);
    }

    // nome da imagem usada para desenhar o objeto
    @Override
    public String getName() {
        return "cracked-wall";
    }

}
