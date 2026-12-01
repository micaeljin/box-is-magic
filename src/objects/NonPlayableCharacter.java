package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class NonPlayableCharacter extends GameCharacter {

    // construtor: cria a personagem nao jogavel na posicao dada, virada para a direcao dada
    public NonPlayableCharacter(Point2D position, Direction direction) {
        super(position, direction);
    }

    // acao executada sempre que o jogador se move na direcao d
    public abstract void onPlayerMoved(Direction d);
}