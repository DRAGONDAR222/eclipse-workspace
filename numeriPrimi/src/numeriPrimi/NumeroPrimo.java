package numeriPrimi;

public class NumeroPrimo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	// Funzione per verificare se un numero è primo
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

}

