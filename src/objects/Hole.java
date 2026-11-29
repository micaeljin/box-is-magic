package objects;

import pt.iscte.poo.utils.Point2D;

public class Hole extends StaticObject implements Interactable{

    private boolean covered = false;
    
    // construtor: cria o buraco na posicao dada
    public Hole(Point2D position) {
        super(position);
    }

    // nome da imagem usada para desenhar o objeto
    @Override
    public String getName() {
        return "hole";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override
    public int getLayer() {
        return 1;
    }

    // se o buraco nao estiver tapado, o objeto que entra cai nele
    @Override 
    public void interact(GameObject other) {
        if (!covered) {
            other.fallInto(this);
        }
    }

    // tapa o buraco (os objetos passam a poder andar por cima)
    public void cover() {
        covered = true;
    }
}
