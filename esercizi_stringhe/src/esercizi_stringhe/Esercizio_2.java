package esercizi_stringhe;
import java.util.Scanner;

public class Esercizio_2 {
	
	/*Il programma legge una stringa da tastiera e la deve interpretare come una data. 
	Il formato dovrà essere GG/MM/AAAA (non eseguire controlli sul formato)
	A questo punto ne estrae i vari campi (giorno, mese ed anno) convertendoli in formato numerico ed infine stampa a video i risultati.
	
	Il mese deve essere stampato in formato testuale:
	1 sarà Gennaio ,  2  sarà Febbraio, e cosi via 
	Esempio:
	12/05/2022 >> 12 Maggio 2022
	*/

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("inserisci giorno/mese/anno");
		String parola = sc.nextLine();
		
		int giorno = Integer.parseInt(parola.substring(0, 2));
		int mese = Integer.parseInt(parola.substring(3, 5));
		int anno = Integer.parseInt(parola.substring(6));
		
		System.out.println(giorno + "/" + mese + "/" + anno);
		
		sc.close();
	}
}
