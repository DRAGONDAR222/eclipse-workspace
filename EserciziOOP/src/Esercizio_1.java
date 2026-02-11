import java.util.Date;

public class Esercizio_1 {
	
	/*Scrivere una classe java con il metodo main che calcola quante ore e quanti minuti mancano alla fine della lezione
	 */
	
    public static void main(String[] args) {
        Date d1 = new Date(); 
        Date d2 = new Date(125, 10, 28, 19, 30); 

        long diff = d2.getTime() - d1.getTime();  
        
        long ore = diff / (1000 * 60 * 60);
        long min = (diff / (1000 * 60)) % 60;

        System.out.println("Ore mancanti: " + ore);
        System.out.println("Minuti mancanti: " + min);
    }
}
