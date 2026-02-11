package esercizi_base;

import java.util.Scanner;

public class Esercizio_3 {
	
	/*Esercizio n. 3
	Letto dalla tastiera un numero intero n > 0, stampare il fattoriale di n.
	Definizione di fattoriale: per n>1
	n! = n * ( n -1 ) * ( n -2 )... * 1.
	Per n= 1, n! = 1 */

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("inserisci un numero > 0");
		
		int first_number;

		while (true) {
			first_number = sc.nextInt();
			if (first_number > 0) {
				break;
			}
			else {
				System.out.println("il numero deve essere > 0");
			}
		}

		
		int result = first_number;
		
	for (int i = 1; i < first_number; i++) {
		result *= i;
	}
	
		
		System.out.println(result);		
		
		
		sc.close();

	}

}
