package objects;

import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.game.Room;

import java.util.List;

public class Bomb extends PushableObject implements Tickable{
    private boolean lit;
    private int ticks = 0;
    private final static int FUSE_TICKS = 10;

    // construtor: cria a bomba apagada na posicao p
    public Bomb(Point2D p) {
        super(p);
        lit = false;
    }

    // nome da imagem usada para desenhar o objeto
    @Override 
    public String getName() {
        return "bomb";
    }

    // camada de desenho (numeros maiores ficam por cima)
    @Override 
    public int getLayer() {
        return 2;
    }

    // empurra a bomba; se foi uma personagem a empurrar, acende o rastilho
    @Override 
    public boolean push(Direction d, GameObject pusher) {
        boolean moved = super.push(d, pusher);
        if (moved && pusher instanceof PlayableCharacter) {
            lit = true;
        }
        return moved;
    }

    // conta os ticks depois de acesa e explode ao fim de FUSE_TICKS
    @Override 
    public void tick() {
        if (!lit) return;
        ticks++;
        if (ticks >= FUSE_TICKS) {
            explode();
        }
    }

    // destroi tudo na posicao da bomba e nas 8 posicoes a volta
    public void explode() {
        Room r = GameEngine.getInstance().getCurrentRoom();
        List<Point2D> area = getPosition().getWideNeighbourhoodPoints();
        area.add(getPosition());

        for (Point2D p: area) {
            for (GameObject o: r.getObjectsAt(p)) {
                o.destroy();
            }
        }
    }
}
