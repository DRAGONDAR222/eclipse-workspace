package prenotazioneVoli;

public class Simulazione {

	public static void main(String[] args) {
        Assegnatore assegnatore = new Assegnatore(10);
        
        Cliente c1 = new Cliente("Cliente1", 3, assegnatore);
        Cliente c2 = new Cliente("Cliente2", 4, assegnatore);
        Cliente c3 = new Cliente("Cliente3", 2, assegnatore);
        Cliente c4 = new Cliente("Cliente4", 3, assegnatore);

        c1.start();
        c2.start();
        c3.start();
        c4.start();

        try {
            c1.join();
            c2.join();
            c3.join();
            c4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
	}
}
