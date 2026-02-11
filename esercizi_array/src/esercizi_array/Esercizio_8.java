package esercizi_array;

public class Esercizio_8 {
	
	/*Esercizio n. 8 – elementi diversi
	Letti in input due array A e B, di lunghezza n ed m, stampare tutti gli elementi presenti in B, ma non in A.
	*/
	public static void main(String[] args) {
			
		int[] a1 = {2, 5, 7, 10, 12};
		int[] a2 = {1, 4, 7, 10, 15};
			
		for (int i : a1) {
			boolean trovato = false;
			
			for (int j : a2) {
				if (j == i) {
					trovato = true;
					break;
				}
			}
			
		if (!trovato) {
			System.out.println(i + "è solo in a1");
			}	
		}

	}

}
