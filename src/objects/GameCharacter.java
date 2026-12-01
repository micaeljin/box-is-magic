package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class GameCharacter extends MovableObject {
    private Direction direction;

    // construtor: cria a personagem na posicao dada, virada para a direcao dada
    public GameCharacter(Point2D position, Direction direction) {
        super(position);
        this.direction = direction;
    }

    // vira a personagem para a direcao d e tenta mexe-la
    @Override
    public boolean move(Direction d) {
        direction = d;
        return super.move(direction);
    }

    // converte a letra do ficheiro (u, d, l, r) numa Direction
    public static Direction directionFromLetter(String letter) {
        switch (letter.trim().toLowerCase()) {
            case "u": return Direction.UP;
            case "d": return Direction.DOWN;
            case "l": return Direction.LEFT;
            case "r": return Direction.RIGHT;
            default:
                throw new IllegalArgumentException("Direcao invalida: " + letter);
        }
    }

    // devolve a direcao para onde a personagem esta virada
    public Direction getDirection() {
        return direction;
    }

    // camada de desenho comum a todas as personagens (ficam por cima dos outros objetos)
    @Override
    public int getLayer() {
        return 3;
    }
}