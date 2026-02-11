package esercizi_array;

import java.util.Scanner;

public class Esercizio_4 {
	
	/*Esercizio n. 4 – somma elementi array
	Creare un array A di n numeri interi e popolarlo dinamicamente.
	Calcolare e stampare:
	    • la somma di tutti gli elementi
	    • la somma degli elementi di posto pari (il posto zero viene contato nei pari!)
	    • la somma degli elementi di posto dispari
	    • la media aritmetica di tuti gli elementi
	*/
	
	public static void main(String[] args) {
		
		int[] casual_array = {1,2,3,4,5,6};
		
		int sum = 0;
		int sum_pari = 0;
		int sum_dispari = 0;
		
		for (int i = 0; i < casual_array.length; i++) {
			sum += casual_array[i];
			if (i%2==0) {
				sum_pari += casual_array[i];
			} else {
				sum_dispari += casual_array[i];
			}
		}
		
		int media = sum / casual_array.length;
		
		System.out.println("somma: " + sum);
		System.out.println("somma pari: " + sum_pari);
		System.out.println("somma dispari: " + sum_dispari);
		System.out.println("media: " + media);
		
		
	}

}
