package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

public class Wall extends StaticObject {
    
    // construtor: cria a parede na posicao dada
    public Wall(Point2D position) {
        super(position);
    }

    // nome da imagem usada para desenhar o objeto
    @Override
    public String getName() {
        return "wall";
    }

    // as paredes nao podem ser atravessadas
    @Override 
    public boolean isTransposable() {
        return false;
    }

    // ao ser destruida, a parede passa a parede rachada
    @Override 
    public void destroy() {
        Room r = GameEngine.getInstance().getCurrentRoom();
        r.removeObject(this);
        r.addToGame(new CrackedWall(getPosition()));
    }
}
