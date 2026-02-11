package esercizi_base;

import java.util.Scanner;

import numeriPrimi.NumeroPrimo;

public class Esercizio_6 {

	/*
	 * Esercizio n. 6 Letto dalla tastiera un numero intero n > 0, eseguire la
	 * scomposizione in fattori primi, stampando tutti i divisori. Esempio: inserito
	 * 12, la scomposizione sarebbe 22 * 3, cioè 4*3. Il programma deve stampare
	 * 2*2*3 Se il numero fosse primo, il programma avvisa con la stampa “il numero
	 * è primo”
	 */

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
			
		int i = 2;
		String out = "";
		
		if (NumeroPrimo.isPrime(first_number)) {
			System.out.println("il numero è primo");
		} else {
			while (first_number > 1) {
			    if (NumeroPrimo.isPrime(i)) {
			        if (first_number % i == 0) {
			            out += (out == "" ? "" : "*") + i;
			            first_number /= i;
			        } else {
			            i++;
			        }
			    } else {
			        i++;
			    }
			}
		System.out.println(out);
		sc.close();
		}
	}
}
