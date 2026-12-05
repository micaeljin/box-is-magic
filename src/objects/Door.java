package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Door extends StaticObject implements Interactable {

    // construtor: cria a porta na posicao dada
    public Door(Point2D position) {
        super(position);
    }

    // nome da imagem usada para desenhar o objeto
    @Override
    public String getName() {
        return "door";
    }

    // as portas nao podem ser atravessadas sem chave
    @Override
    public boolean isTransposable() {
        return false;
    }

    // quando a chave entra na porta, ambas desaparecem
    @Override 
    public void interact(GameObject other) {
        if (other instanceof Key) {
            Room r = GameEngine.getInstance().getCurrentRoom();
            r.removeObject(this);
            r.removeObject(other);
        }
    }
}
