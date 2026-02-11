package esercizi_array;

import java.util.Scanner;

public class Esercizio_1 {
	
	/*
	Esercizio n. 1 – copia array
	Letto in input un array A di n numeri interi, creare un secondo array della stessa dimensione e popolarlo copiando tutti gli elementi del primo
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
	
		System.out.println("nuovo array = al primo");
		for (int i = 0; i < B.length; i++) {;
			B[i] = A[i];
			if (i < B.length) {
				System.out.print(B[i] + ((i + 1) < B.length ? "," : ""));
			}
			sc.close();
			
		}
		

	}

}
