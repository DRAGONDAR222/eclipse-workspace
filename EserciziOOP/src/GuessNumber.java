import java.util.Scanner;
import java.util.Random;

public class GuessNumber {
	
	public static void main(String[] args) {
		
	    Scanner sc = new Scanner(System.in);
	    Random rnd = new Random();
		int count = 0;
		int numero = rnd.nextInt(1,10); 
	    
		while (true) {
			count ++;
			System.out.println("inserisci un numero: ");
			int num = sc.nextInt();
			
			if (numero == num) {
				System.out.println("Esatto! Hai indovinato con " + count + " tentativi ");
				break;
			} else if (num < numero) {
				System.out.println("Troppo piccolo, riprova con un numero maggiore");
			} else {
				System.out.println("Troppo grande, riprova con un numero minore");			
			}
			
		}
	
	
	}

}
