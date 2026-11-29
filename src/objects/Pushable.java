package objects;
import pt.iscte.poo.utils.Direction;

public interface Pushable {
    // empurra o objeto na direcao d; devolve true se conseguiu mexer-se
    boolean push(Direction d, GameObject pusher);

    // indica se este objeto pode ser empurrado pelo pusher
    boolean canBePushedBy(GameObject pusher);
}
