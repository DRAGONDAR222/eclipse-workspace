package contest;

public class Main {
    public static void main(String[] args) {
        // Creo il contest
        Contest contest = new Contest();

        // Creo alcuni performer
        Performer p1 = new Performer();
        p1.setNome("Alice");

        Performer p2 = new Performer();
        p2.setNome("Bob");

        Performer p3 = new Performer();
        p3.setNome("Charlie");

        // Li iscrivo al contest
        contest.signUp(p1);
        contest.signUp(p2);
        contest.signUp(p3);

        // Registro dei voti con try/catch
        try {
            contest.registerVoteFor(p1);
            contest.registerVoteFor(p1);
            contest.registerVoteFor(p2);
        } catch (Exception e) {
            System.out.println("Errore nel registrare il voto: " + e.getMessage());
        }

        // Stampo lo stato dei voti
        System.out.println("Voti dei performer:");
        for (Performer p : contest.getArtisti()) {
            System.out.println(p.getNome() + ": " + p.getVoto());
        }

        // Trovo il vincitore con try/catch
        try {
            Performer winner = contest.getWinner();
            System.out.println("\nVincitore: " + winner.getNome() + " con " + winner.getVoto() + " voti");
        } catch (Exception e) {
            System.out.println("Errore nel determinare il vincitore: " + e.getMessage());
        }
    }
}
