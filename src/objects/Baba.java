package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Baba extends PlayableCharacter {

    // construtor: cria a baba na posicao dada, virada para a direcao dada
    public Baba(Point2D position, Direction direction) {
        super(position, direction);
    }

    // nome da imagem conforme a direcao para onde a baba esta virada
    @Override
    public String getName() {
        switch(getDirection()) {
            case UP: return "baba-u";
            case DOWN: return "baba-d";
            case LEFT: return "baba-l";
            default: return "baba-r";
        }
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override
    public int getLayer() {
        return 3;
    }
}
