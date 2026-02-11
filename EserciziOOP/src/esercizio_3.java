import java.util.Date;

public class esercizio_3 {
	
	/*Versione 1: assumere che la lezione termina alle 18.00
	 */
	
    public static void main(String[] args) {
        Date d1 = new Date(); 
        Date d2 = new Date(125, 10, 28, 18, 00); 

        long diff = d2.getTime() - d1.getTime();  
        
        long ore = diff / (1000 * 60 * 60);
        long min = (diff / (1000 * 60)) % 60;

        System.out.println("Ore mancanti: " + ore);
        System.out.println("Minuti mancanti: " + min);
    }
}
