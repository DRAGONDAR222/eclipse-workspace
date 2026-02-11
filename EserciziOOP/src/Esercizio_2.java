import java.util.Date;
import java.util.Scanner;

public class Esercizio_2{
	
	/*Versione 2: consentire all’utente di inserire l’orario di uscita (acquisendo le ore e i minuti con 2 letture separate)
	*/
    public static void main(String[] args) {
        Date d1 = new Date(); 
        
		Scanner sc = new Scanner(System.in);
		
		System.out.println("inserisci le ore e i minuti");
		
        int ore = sc.nextInt();
        int minuti = sc.nextInt();
		
        Date d2 = new Date(125, 10, 28, ore, minuti); 

        long diff = d2.getTime() - d1.getTime();  
        
        long ore_rimanenti = diff / (1000 * 60 * 60);
        long min_rimanenti = (diff / (1000 * 60)) % 60;

        System.out.println("Ore mancanti: " + ore_rimanenti);
        System.out.println("Minuti mancanti: " + min_rimanenti);
        
        sc.close();
    }
}