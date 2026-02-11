package esercizi_array;

import java.util.Scanner;

public class Esercizio_2 {

	/*
	 * Esercizio n. 2 - inversione array Letto in input un array A di n numeri
	 * interi, creare un secondo array B della stessa dimensione e popolarlo
	 * invertendo l’ordine degli elementi del primo.
	 */

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("inserisci la lunghezza dell'array");

		int array_length = sc.nextInt();

		int[] A = new int[array_length];

		for (int i = 0; i < A.length; i++) {
			System.out.println("inserisci un intero");
			A[i] = sc.nextInt();
		}

		int[] B = new int[A.length];

		System.out.println("nuovo array = al primo invertito");

		for (int i = B.length - 1, j = 0; i >= 0 && j < B.length; i--, j++) {
		    B[j] = A[i];
		    System.out.print(B[j] + (j + 1 < B.length ? "," : ""));
		}
		
		sc.close();
	}

}

