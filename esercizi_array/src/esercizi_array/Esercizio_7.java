package esercizi_array;

import java.util.Scanner;

public class Esercizio_7 {
	/*
	Esercizio n. 7 – elementi comuni
	Letti in input due array A e B, di lunghezza n ed m, stampare tutti gli elementi comuni ad A e B.
	*/
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("inserisci la lunghezza dell'array");
		
		int A_length = sc.nextInt();

		int[] A = new int[A_length];
		
		for (int i = 0; i < A.length; i++) {
			System.out.println("inserisci un intero");
			A[i] = sc.nextInt();
		}
		
		System.out.println("inserisci la lunghezza dell'array");
			
		int B_length = sc.nextInt();

		int[] B = new int[B_length];
			
		for (int i = 0; i < B.length; i++) {
				System.out.println("inserisci un intero");
				B[i] = sc.nextInt();
			}
		
		for (int x : A) {
		    for (int y : B) {
		        if (x == y) {
		            System.out.println("Comune: " + x);
		        }
		    }
		}
		
		sc.close();
		

	}

	
}
