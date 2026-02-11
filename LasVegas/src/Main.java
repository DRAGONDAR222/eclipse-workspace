public class Main {

    public static void main(String[] args) {

        // 1. Creo il casino e il dado
        Casino c = new Casino("MonteCarlo", 1000);
        Dado d = new Dado();

        // 2. Creo un giocatore
        Giocatore g = new Giocatore("Dario", 100);

        // 3. Il giocatore punta 10€ sul numero 3
        g.punta(10, 3);
        System.out.println("Il giocatore punta " + g.puntata + " sul numero " + g.numeroGiocato);

        // 4. Il casino valuta le puntate
        int[] puntate = { g.puntata };  // singolo giocatore
        boolean puòPagare = c.valutaPuntate(puntate);
        System.out.println("Il casino ha capitale: " + c.getCapitale());
        System.out.println("Il casino può pagare? " + puòPagare);

        // 5. Estrazione del dado
        int estrazione = d.estrai();
        System.out.println("Esce il numero: " + estrazione);

        // 6. Se il numero del giocatore esce, incassa
        if (estrazione == g.numeroGiocato) {
            System.out.println("Il giocatore ha VINT0!");
            g.incassa();
        } else {
            System.out.println("Il giocatore ha perso.");
        }

        // 7. Risultati finali
        System.out.println("Budget finale del giocatore: " + g.getBudget());
        System.out.println("Capitale finale del casino: " + c.getCapitale());

        // 8. Reset della puntata
        g.reset();
    }
}
