package esercizi_base;

import java.util.Scanner;

public class Esercizio_1 {
	
	//Esercizio n. 1
	//Letti dalla tastiera due interi n > 0 e k > 0, stampare il valore di nk.


	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("inserisci 2 numeri > 0");
		
		int first_number;
		int second_number;
		
		while (true) {
			first_number = sc.nextInt();
			if (first_number > 0) {
				break;
			}
			else {
				System.out.println("il numero deve essere > 0");
			}
		}
		
		
		while (true) {
			second_number = sc.nextInt();
			if (second_number > 0) {
				break;
			}
			else {
				System.out.println("il numero deve essere > 0");
			}
		}
		
		int result = first_number;
		
	for (int i = 1; i < second_number; i++) {
		result *= second_number;
	}
	
		
	System.out.println(result);

	sc.close();
	}

}
