package esercizi_stringhe;

import java.util.Scanner;

public class Esercizio_3 {
	
	/*Scrivere un programma che legge una stringa da tastiera e indica se la stringa inserita è palindroma, cioè se contiene la stessa sequenza di caratteri leggendola da destra e da sinistra.
	Tecnica risolutiva:
	Creazione di una copia invertita della stringa
	Esempi di stringhe palindrome:
	anna >> palindromo
	itopinonavevanonipoti >> palindromo*/

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("inserisci una parola");
		String parola = sc.nextLine();
		
		boolean isPalindromo = true;
		
		for (int i = 0; i < parola.length(); i++) {
			if (parola.charAt(i) != parola.charAt(parola.length() - (i +1))){
				System.out.println("NON palindromo");
				isPalindromo = false;
				break;
			}
			
		}
		
		if (isPalindromo) {
			System.out.println("palindromo");}
		
}
}
