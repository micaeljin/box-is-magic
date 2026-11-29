package objects;
import pt.iscte.poo.utils.Point2D;

public class Rock extends PushableObject {
    // construtor: cria a pedra na posicao p
    public Rock(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "rock";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override 
    public int getLayer() {
        return 2;
    }
}
