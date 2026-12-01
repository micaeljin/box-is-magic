package objects;
import pt.iscte.poo.utils.Point2D;

public class Acid extends PushableObject implements Interactable {
    
    // construtor: cria o acido na posicao p
    public Acid(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "acid";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override 
    public int getLayer() {
        return 2;
    }

    // o acido pode ser atravessado
    @Override 
    public boolean isTransposable() {
        return true;
    }

    // so pode ser empurrado por objetos que nao sejam personagens nem pedras
    @Override
    public boolean canBePushedBy(GameObject pusher) {
        return !(pusher instanceof PlayableCharacter || pusher instanceof Rock);
    }

    // destroi a pedra ou a personagem que entra no acido
    @Override 
    public void interact(GameObject other) {
        if (other instanceof Rock || other instanceof GameCharacter) {
            other.destroy();
        }
    }
}
