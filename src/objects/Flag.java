package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Flag extends PushableObject implements Interactable{
    // construtor: cria a bandeira na posicao p
    public Flag(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "flag";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override 
    public int getLayer() {
        return 2;
    }

    // a bandeira pode ser atravessada
    @Override 
    public boolean isTransposable() {
        return true;
    }

    // nao pode ser empurrada por personagens (estas passam por cima)
    @Override 
    public boolean canBePushedBy(GameObject pusher) {
        return !(pusher instanceof GameCharacter);
    }

    // a personagem que chega a bandeira passa de nivel
    @Override 
    public void interact(GameObject other) {
        if (other instanceof PlayableCharacter) {
            GameEngine.getInstance().requestNextLevel();
        }
    }
}
