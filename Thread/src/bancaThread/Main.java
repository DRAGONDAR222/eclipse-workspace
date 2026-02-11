package bancaThread;

public class Main {

    public static void main(String[] args) {

        Banca banca = new Banca();

        for (ThreadConto conto : banca.getConti()) {
            conto.start();
        }

        ThreadPatrimonio tp = new ThreadPatrimonio(banca);
        tp.start();
    }
}
