package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Tree extends StaticObject {

    // construtor: cria a arvore
    public Tree(Point2D position) {
        super(position);
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "tree";
    }

    // as arvores nao podem ser atravessadas
    @Override 
    public boolean isTransposable() {
        return false;
    }

    // ao ser destruida, a arvore desaparece
    @Override 
    public void destroy() {
        GameEngine.getInstance().getCurrentRoom().removeObject(this);
    }
}
