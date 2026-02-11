package geometria;

import java.util.Scanner;

public class Geometria {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("Quale figura vuoi creare?");
            System.out.println("1 = Rettangolo");
            System.out.println("2 = Cerchio");
            int scelta = sc.nextInt();

            Rettangolo r = null;
            Cerchio c = null;

            if (scelta == 1) {
                System.out.println("Inserisci la base:");
                int base = sc.nextInt();
                System.out.println("Inserisci l'altezza:");
                int altezza = sc.nextInt();
                r = new Rettangolo(base, altezza);

            } else if (scelta == 2) {
                System.out.println("Inserisci il raggio:");
                double raggio = sc.nextDouble();
                c = new Cerchio(raggio);
            }
  
            System.out.println("Vuoi conoscere:");
            System.out.println("1 = Area");
            System.out.println("2 = Perimetro");
            int operazione = sc.nextInt();

            if (r != null) {
                if (operazione == 1) {
                    System.out.println("Area: " + r.calcolaArea());
                } else {
                    System.out.println("Perimetro: " + r.calcolaPerimetro());
                }

            } else if (c != null) {
                if (operazione == 1) {
                    System.out.println("Area: " + c.calcolaArea());
                } else {
                    System.out.println("Perimetro: " + c.calcolaPerimetro());
                }
            }

            System.out.println("Vuoi creare un'altra figura? (1 = sì, altro = no)");
            if (sc.nextInt() != 1) {
                break;
            }
        }

        sc.close();
    }
}
