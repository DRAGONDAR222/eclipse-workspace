package esercizi_base;

import java.util.Scanner;

public class Esercizio_4 {

    /*
     Esercizio n. 4 (Quadrato o rettangolo?)
     Siano dati 2 punti nel piano cartesiano A (x1, y1) e B (x2, y2).
     Considerare il parallelogramma che si ottiene aggiungendo il punto C (x1, y2)
     e il punto D (x2, y1) e congiungendo i 4 punti nell'ordine A, C, B, D.
     Scrivere un programma che legge i valori x1, y1 e x2, y2, verifica se si ottiene
     un quadrato oppure un rettangolo. Poi stampa il perimetro e l'area.
     Nota: usare la libreria Math.
    */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("inserisci le coordinate del punto A");

        double ax = sc.nextInt();
        double ay = sc.nextInt();

        System.out.println("inserisci le coordinate del punto B");

        double bx = sc.nextInt();
        double by = sc.nextInt();

        System.out.println("inserisci le coordinate del punto C");

        double cx = sc.nextInt();
        double cy = sc.nextInt();

        System.out.println("inserisci le coordinate del punto D");

        double dx = sc.nextInt();
        double dy = sc.nextInt();

        double AC = Math.sqrt(
            Math.pow(cx - ax, 2) +
            Math.pow(cy - ay, 2)
        );
        double CB = Math.sqrt(
            Math.pow(bx - cx, 2) +
            Math.pow(by - cy, 2)
        );
        double BD = Math.sqrt(
            Math.pow(dx - bx, 2) +
            Math.pow(dy - by, 2)
        );
        double DA = Math.sqrt(
            Math.pow(ax - dx, 2) +
            Math.pow(ay - dy, 2)
        );

        double area;
        double perimetro;

        if (AC == CB && CB == BD && BD == DA) {
            System.out.println("e' un quadrato");
            area = AC * AC;
            perimetro = AC * 4;

            System.out.println("l'area e': " + area);
            System.out.println("il perimetro e': " + perimetro);

        } else {
            System.out.println("e' un rettangolo generico");
            area = AC * CB;
            perimetro = AC + CB + BD + DA;

            System.out.println("l'area e': " + area);
            System.out.println("il perimetro e': " + perimetro);
        }

    }
}
