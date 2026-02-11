package esercizi_base;

import java.util.Scanner;

public class Esercizio_7 {
	
	/*
	Esercizio n. 7
	Letti dalla tastiera 2 numeri g e m, che rappresentino il giorno g del mese m, calcolare e stampare il numero di giorni trascorsi dall’inizio dell’anno (assumiamo di NON essere in un anno bisestile)
	Esempio: ricevo in input 1 e 2 (cioè il primo di febbraio), allora l’output deve essere “dall’inizio dell’anno sono trascorsi 31 giorni” (quindi il giorno stesso non si conta)
	Casi particolari: 
	    • inserendo 1, 1 devo avere “dall’inizio dell’anno sono trascorsi 0 giorni”
	    • inserendo 31, 12 devo avere “dall’inizio dell’anno sono trascorsi 364 giorni”
	    • inserendo una coppia g, m che non corrisponde ad una data reale, si riceve un messaggio d’errore “valori giorno/mese non coerenti”
	*/
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("inserisci 2 numeri > 0");
		
		int g;
		int m;
		
		while (true) {
			g = sc.nextInt();
			if (g > 0) {
				break;
			}
			else {
				System.out.println("il numero deve essere > 0");
			}
		}
		
		
		while (true) {
			m = sc.nextInt();
			if (m > 0) {
				break;
			}
			else {
				System.out.println("il numero deve essere > 0");
			}
		}
		
		int gennaio = 31;
		int febbraio = 28;
		int marzo = 31;
		int aprile = 30;
		int maggio = 31;
		int giugno = 30;
		int luglio = 31;
		int agosto = 31;
		int settembre = 30;
		int ottobre = 31;
		int novembre = 30;
		int dicembre = 31;
		

	}

}
