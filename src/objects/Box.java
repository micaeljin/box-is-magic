package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.RuleManager;
import pt.iscte.poo.utils.Point2D;

public class Box extends PushableObject implements Interactable{

    private boolean inHole = false;

    // construtor: cria a caixa na posicao p
    public Box(Point2D p) {
        super(p);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "box";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override 
    public int getLayer() {
        return 2;
    }

    // atalho para as regras ativas do jogo
    private RuleManager rules() {
        return GameEngine.getInstance().getRules();
    }

    // pode ser atravessada se BOX IS STOP nao estiver ativo ou se estiver num buraco
    @Override 
    public boolean isTransposable() {
        return !rules().isActive(Property.STOP) || inHole;
    }

    // so pode ser empurrada com BOX IS MOVE ativo e se nao estiver num buraco
    @Override 
    public boolean canBePushedBy(GameObject pusher) {
        return !inHole && rules().isActive(Property.MOVE);
    }

    // ao cair num buraco, tapa-o e fica presa nele
    @Override
    public void fallInto(Hole hole) {
        hole.cover();
        inHole = true;
    }

    // com BOX IS WIN ativo, a personagem que entra na caixa passa de nivel
    @Override 
    public void interact(GameObject other) {
        if (other instanceof PlayableCharacter && rules().isActive(Property.WIN)) {
            GameEngine.getInstance().requestNextLevel();
        }
    }
}
