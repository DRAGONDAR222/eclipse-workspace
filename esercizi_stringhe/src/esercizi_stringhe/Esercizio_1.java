package esercizi_stringhe;

public class Esercizio_1 {
	
	public static void main(String[] args) {
	
	
	/*Il programma legge una stringa da tastiera e controlla se il testo inserito è composto solo da cifre o se sono presenti anche delle lettere.
	NB: un carattere c è una cifra se c >= ‘0’ && c <=‘9’
	Stampa a video 
	“testo numerico” oppure “testo NON numerico”.
	
	Esempio:
	Oggi sono al corso >> testo NON numerico
	2001 Odissea nello spazio >> testo NON numerico
	12345 >> testo numerico*/
	
		isNumeric("Oggi sono al corso");
		isNumeric("2001 Odissea nello spazio ");
		isNumeric("12345");
		
	}


	public static boolean isNumeric(String frase) {
	    for (int i = 0; i < frase.length(); i++) {
	        char c = frase.charAt(i);
			if(c < '0' || c > '9') {
				System.out.println("testo NON numerico");
				return false;
			}
		}
		System.out.println("testo numerico");
		return true;
	}

}
