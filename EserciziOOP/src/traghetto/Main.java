package traghetto;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // Creazione persone
        Persona p1 = new Persona("Mario", "Rossi");
        Persona p2 = new Persona("Luigi", "Bianchi");
        Persona p3 = new Persona("Anna", "Verdi");
        Persona p4 = new Persona("Giulia", "Neri");

        // Creazione lista di persone per Auto
        ArrayList<Persona> personeAuto = new ArrayList<>();
        personeAuto.add(p1);
        personeAuto.add(p2);

        // Creazione Auto di tipo MINI
        Auto auto1 = new Auto("AB123CD", personeAuto, TipoAuto.MINI);

        // Creazione lista di persone per Tir
        ArrayList<Persona> personeTir = new ArrayList<>();
        personeTir.add(p3); // conducente
        personeTir.add(p4); // passeggero

        // Creazione Tir con merce
        Tir tir1 = new Tir("XY987ZT", personeTir, 20);

        // Creazione biglietteria
        Biglietteria biglietteria = new Biglietteria(0.0);

        // Aggiunta veicoli alla coda (FIFO)
        biglietteria.aggiungiCoda(auto1);
        biglietteria.aggiungiCoda(tir1);

        // Stampa cassa iniziale
        System.out.println("Cassa iniziale: " + biglietteria.getCassa());

        // Ricezione pagamento per primo veicolo in coda (Auto)
        Tariffabile pagato1;
		try {
			pagato1 = biglietteria.riceviPagamento();
	        System.out.println("Veicolo pagato: " + ((Veicolo) pagato1).getTarga());
	        System.out.println("Cassa dopo primo pagamento: " + biglietteria.getCassa());
		} catch (VoidException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println(e.getLocalizedMessage());
		}

        // Ricezione pagamento per secondo veicolo in coda (Tir)
        Tariffabile pagato2;
		try {
			pagato2 = biglietteria.riceviPagamento();
	        System.out.println("Veicolo pagato: " + ((Veicolo) pagato2).getTarga());
	        System.out.println("Cassa dopo secondo pagamento: " + biglietteria.getCassa());
		} catch (VoidException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println(e.getLocalizedMessage());
		}

        // Verifica lista veicoli rimanenti
        System.out.println("Veicoli rimanenti in coda: " + biglietteria.getFIFO().size());
    }
}
