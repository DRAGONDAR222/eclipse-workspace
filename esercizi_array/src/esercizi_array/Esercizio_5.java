package esercizi_array;

public class Esercizio_5 {

	/*
	 * Esercizio n. 5 – stampa zigzag Letto in input un array A di n numeri interi,
	 * stampare gli elementi a zigzag, cioè il primo e l'ultimo, poi il secondo e il
	 * penultimo, e così via. NB: assumiamo la dimensione pari.
	 */

	public static void main(String[] args) {

		int[] casual_array = { 1, 2, 3, 4, 5, 6 };

		for (int i = 0; i < casual_array.length / 2; i++) {

				System.out.println(casual_array[i]);

				System.out.println(casual_array[casual_array.length - (i + 1)]);


		}
	}

}
