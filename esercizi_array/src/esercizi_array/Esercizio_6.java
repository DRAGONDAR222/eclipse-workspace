package esercizi_array;

public class Esercizio_6 {
	
	/*
	Esercizio n. 6 - inversione array vers.2
	Letto in input un array A di n numeri interi, invertire l’ordine degli elementi.
	NB: utilizzare il SOLO array iniziale.
	Esempio: se A è (10,27,13, 4), allora devo ottenere A (4,13,27,10)
	Al termine dell’elaborazione stampare l'array A.
	*/
	
	public static void main(String[] args) {
		
		int[] casual_array = { 1, 2, 3, 4, 5, 6 };
		
		for (int i = 0; i < casual_array.length /2 ; i++) {
			int temp = casual_array[i];
			casual_array[i] = casual_array[casual_array.length - (i + 1)];
			casual_array[casual_array.length - (i + 1)] = temp;
		}
		
		for (int i : casual_array) {
			System.out.println(i);
		}
	}

}
