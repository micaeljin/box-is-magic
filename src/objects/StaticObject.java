package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class StaticObject extends GameObject {
    
    // construtor: cria o objeto estatico na posicao dada
    public StaticObject(Point2D position) {
        super(position);
    }

    // por omissao, os objetos estaticos nao sao destruidos pelas explosoes
    @Override 
    public void destroy() {
        return;
    }

    // camada de desenho comum aos objetos estaticos (numeros maiores ficam por cima)
    @Override
    public int getLayer() {
        return 1;
    }
}
