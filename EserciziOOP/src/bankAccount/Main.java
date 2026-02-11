package bankAccount;

import java.util.ArrayList;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        try {
            // Creo la banca
            Bank banca = new Bank("BancaTest", 100000);

            // Creo conti
            BankAccount conto1 = new BankAccount("Mario Rossi", 1, 500);
            SavingAccount conto2 = new SavingAccount(5, 3, "Luigi Bianchi", 2, 1000);

            // Aggiungo conti alla banca
            banca.open(conto1);
            banca.open(conto2);

            // Mostro saldo iniziale
            System.out.println("Saldo iniziale conto1: " + conto1.getSaldo());
            System.out.println("Saldo iniziale conto2: " + conto2.getSaldo());

            // Versamento su conto1
            conto1.gestisciMovimento(new Movimento(TipoMovimento.VERSAMENTO, new Date(), 200));
            System.out.println("Saldo conto1 dopo versamento 200: " + conto1.getSaldo());

            // Prelievo su conto2
            conto2.gestisciMovimento(new Movimento(TipoMovimento.PRELIEVO, new Date(), 300));
            System.out.println("Saldo conto2 dopo prelievo 300: " + conto2.getSaldo());

            // Trasferimento tra conti
            banca.trasferisci(100, conto1, conto2, new Date());
            System.out.println("Saldo conto1 dopo trasferimento 100: " + conto1.getSaldo());
            System.out.println("Saldo conto2 dopo trasferimento 100: " + conto2.getSaldo());

            // Aggiungo interesse su conto2
            conto2.aggiungiInteresse();
            System.out.println("Saldo conto2 dopo interesse: " + conto2.getSaldo());

            // Test checkBalance
            System.out.println("Check balance conto1: " + conto1.checkBalance());
            System.out.println("Check balance conto2: " + conto2.checkBalance());

            // Test prelievo oltre saldo (dovrebbe lanciare eccezione)
            try {
                conto1.gestisciMovimento(new Movimento(TipoMovimento.PRELIEVO, new Date(), 10000));
            } catch (IllegalArgumentException e) {
                System.out.println("Eccezione catturata: " + e.getMessage());
            }

            // Test numero massimo prelievi (conto2)
            Date oggi = new Date();
            for (int i = 0; i < 4; i++) {
                try {
                    conto2.gestisciMovimento(new Movimento(TipoMovimento.PRELIEVO, oggi, 10));
                } catch (IllegalStateException e) {
                    System.out.println("Eccezione catturata sul limite prelievi: " + e.getMessage());
                }
            }

            // Calcolo patrimonio banca
            System.out.println("Patrimonio banca: " + banca.calcolaPatrimonio());

        } catch (Exception e) {
            System.out.println("Errore imprevisto: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
