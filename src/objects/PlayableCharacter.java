package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class PlayableCharacter extends GameCharacter {

    // construtor: cria a personagem jogavel na posicao dada, virada para a direcao dada
    public PlayableCharacter(Point2D position, Direction direction) {
        super(position, direction);
    }

    //a morte do jogador, reinicia o nível
    @Override
    public void destroy() {
        GameEngine.getInstance().requestRestart();
    }

    //cair no buraco mata o jogador
    @Override
    public void fallInto(Hole hole){
        destroy();
    }
}