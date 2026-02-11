public class Dado {

    public static final int FACCE = 6;
    public static final int RICARICO = 5;

    public Dado() {

    }

    public int estrai() {
        return (int) (Math.random() * FACCE) + 1;
    }
}
