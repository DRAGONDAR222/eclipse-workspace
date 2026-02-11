package rubrica_telefonica;

public class Main {

    public static void main(String[] args) {

        // Creo una rubrica con capacità 5
        Rubrica rubrica = new Rubrica(5);

        // Creo alcuni contatti
        Contatto c1 = new Contatto("Mario", "Rossi", 11111);
        Contatto c2 = new Contatto("Luca", "Bianchi", 22222);
        Contatto c3 = new Contatto("Anna", "Verdi", 33333);
        Contatto c4 = new Contatto("Paolo", "Neri", 44444);

        // Li inserisco nella rubrica
        rubrica.inserisciContatto(c1);
        rubrica.inserisciContatto(c2);
        rubrica.inserisciContatto(c3);
        rubrica.inserisciContatto(c4);

        // Stampo tutti i contatti
        System.out.println("=== CONTATTI IN RUBRICA ===");
        rubrica.stampaContatti();

        // Mostro contatto in posizione specifica
        System.out.println("\n=== MOSTRA CONTATTO IN POSIZIONE 2 ===");
        Contatto pos2 = rubrica.mostraContatto(2);
        System.out.println(pos2 != null ? pos2 : "Posizione non valida");

        // Cerco un contatto per nome
        System.out.println("\n=== RICERCA PER NOME: 'Anna' ===");
        Contatto cercatoNome = rubrica.cercaContatto("Anna");
        System.out.println(cercatoNome != null ? cercatoNome : "Contatto non trovato");

        // Cerco un contatto per numero
        System.out.println("\n=== RICERCA PER NUMERO: 44444 ===");
        Contatto cercatoNum = rubrica.cercaContatto(44444);
        System.out.println(cercatoNum != null ? cercatoNum : "Contatto non trovato");

        // Numero contatti
        System.out.println("\nNumero contatti presenti: " + rubrica.mostraNumeroContatti());

        // Posti liberi
        System.out.println("Posti liberi nella rubrica: " + rubrica.mostraPostiLiberi());

        // Inserisco un ultimo contatto
        Contatto c5 = new Contatto("Giulia", "Moretti", 55555);
        rubrica.inserisciContatto(c5);

        System.out.println("\n=== DOPO INSERIMENTO DI GIULIA ===");
        rubrica.stampaContatti();
        System.out.println("Posti liberi: " + rubrica.mostraPostiLiberi());

        // Prova ad aggiungere un contatto oltre la capacità
        Contatto c6 = new Contatto("TEST", "FULL", 66666);
        rubrica.inserisciContatto(c6); // non deve entrare

        System.out.println("\n=== DOPO TENTATIVO DI INSERIMENTO OLTRE CAPACITÀ ===");
        rubrica.stampaContatti();
        System.out.println("Posti liberi: " + rubrica.mostraPostiLiberi());
    }
}
