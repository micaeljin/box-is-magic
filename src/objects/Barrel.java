package objects;

import pt.iscte.poo.utils.Point2D;

public class Barrel extends PushableObject {
    // construtor: cria o barril
    public Barrel(Point2D position) {
        super(position);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "barrel";
    }
}
