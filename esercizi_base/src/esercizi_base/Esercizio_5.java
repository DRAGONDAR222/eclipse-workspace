package esercizi_base;

import java.util.Scanner;

public class Esercizio_5 {

	/*
		Esercizio n. 5 (Perimetro del triangolo)
		Siano dati 2 punti nel piano cartesiano A (x1, y1) e B (x2, y2).
		Considerare il triangolo rettangolo che si ottiene aggiungendo il punto C(x2,y1).
		Scrivere un programma che legge in ingresso i valori x1, y1 e x2, y2, calcola e stampa il perimetro del triangolo ottenuto secondo le regole suddette.
		Esempio: se x1 = 1, y1 = 1 e x2 = 2, y2= 2 allora il perimetro sarà 3.414213562373095
		Nota: utilizzare le funzioni della libreria matematica Math per calcolare potenze, radici quadrate, ecc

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

        double AC = Math.sqrt(
            Math.pow(cx - ax, 2) +
            Math.pow(cy - ay, 2)
        );
        double CB = Math.sqrt(
            Math.pow(bx - cx, 2) +
            Math.pow(by - cy, 2)
        );
        double BA = Math.sqrt(
            Math.pow(ax - bx, 2) +
            Math.pow(ay - by, 2)
        );


        double area;
        double perimetro;

        if (AC == CB && CB == BA) {
            area = (AC * CB) / 2;
            perimetro = AC + CB + BA;

            System.out.println("l'area e': " + area);
            System.out.println("il perimetro e': " + perimetro);

        }

    }
}
