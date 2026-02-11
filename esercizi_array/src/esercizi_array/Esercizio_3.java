package esercizi_array;

import java.util.Scanner;

public class Esercizio_3 {
	/*
	Esercizio n. 3 - copia metà array
	Creare un array A di n numeri interi, popolarlo dinamicamente SOLO per metà e stamparlo. Popolare poi la seconda metà con gli stessi valori della prima e stampare nuovamente.
	NB: per semplicità assumiamo che la dimensione dell’array sia un numero pari.
	Es. creo un array da 10 elementi e lo popolo con questi 5 valori (3, 5, 8, 2, 4).  Alla fine l'array deve diventare (3, 5, 8, 2, 4, 3, 5, 8, 2, 4).
	*/
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int array_length;
		
		while (true) {
			System.out.println("inserisci la lunghezza dell'array");
			array_length = sc.nextInt();
			
			if (array_length % 2 == 0) {
				break;
			} else {
				System.out.println("deve essere pari");
			}
			
		}

		int[] A = new int[array_length];

		for (int i = 0; i < A.length / 2; i++) {
			System.out.println("inserisci un intero");
			A[i] = sc.nextInt();
			A[A.length/2 + i] = A[i];
		}

		for (int i = 0; i < A.length; i++) {;
			if (i < A.length) {
				System.out.print(A[i] + ((i + 1) < A.length ? "," : ""));
			}
			sc.close();
		}

	}
}
