package esercizi_array;

import java.util.Iterator;
import java.util.Scanner;

public class esercizio_9 {
	
	/*
	Esercizio n. 9 – gioco lotto 
	Realizzare il gioco del lotto su una sola ruota.
	Creare un array di dimensione 5 per la ruota ed estrarre randomicamente 5 numeri compresi tra 1 e 90. Poi creare un secondo array per la giocata del giocatore: la dimensione sarà scelta dinamicamente (tra 1 e 5),poi il giocatore digita i numeri che vuole giocare (tutti diversi e compresi tra 1 e 90)
	Infine il sistema riporterà quanti numeri sono stati indovinati
	NB: Utilizzare (int)(Math.random()*90)
	 */
	
	public static void main(String[] args) {
	
		int[] ruota = new int[5];
		
		for (int i = 0; i < 5; i++) {
			ruota[i] = (int) (Math.random()*90);
		}
		
		Scanner sc = new Scanner(System.in);
		
		int array_length = (int) (Math.random()*5);
		
		int[] A = new int[array_length];
		
		for (int i = 0; i < A.length; i++) {
			System.out.println("inserisci un intero tra 1 e 90");
			int num = sc.nextInt();
			if (0 < num && num < 90) {
				A[i] = num;
			}
		}
		
		int count = 0;
		
		for (int i : ruota) {
			for (int j : A) {
				if (j==i) {
				count++;
			}
		}
	}
		System.out.println("hai indovinato " + count + " numeri");
}
}
