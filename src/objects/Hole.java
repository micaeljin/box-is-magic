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

    // se o buraco nao estiver tapado: a caixa tapa-o e fica presa, os outros objetos sao destruidos
    @Override
    public void interact(GameObject other) {
        if (covered) return;
        if (other instanceof Box) {
            cover();
            ((Box) other).setInHole();
        } else {
            other.destroy();
        }
    }

    // tapa o buraco (os objetos passam a poder andar por cima)
    public void cover() {
        covered = true;
    }
}
