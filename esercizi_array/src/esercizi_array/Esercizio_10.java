package esercizi_array;

public class Esercizio_10 {

		/*
		Esercizio n. 10 – ordinamento
		Dato in input un array di numeri interi, implementare l’algoritmo del Bubblesort per ordinarlo.
		Alla fine stampare l’array ordinato.
		
		Il Bubblesort è un famoso algoritmo di ordinamento.
		Lo scopo è l’ordine crescente.
		L'insieme di dati viene scansionato, ogni coppia di elementi adiacenti viene comparata ed i due elementi vengono invertiti di posizione se sono nell'ordine sbagliato. Eseguita la prima scansione l’elemento più GRANDE viene posizionato definitivamente alla fine dell’array. Quindi si procede con la scansione del sotto elenco ottenuto ignorando l’elemento già posizionato.
		Dopo aver eseguito un numero di scansioni pari alla (lunghezza – 1) dell’array, l’elenco è sicuramente ordinato.
		Esempio: ho un array di 6 elementi
		Supponiamo di avere 15 6 4 10 11 2
		Inizialmente 15 viene confrontato con 6, ed essendo 15>6, i due numeri vengono scambiati:
		6 15 4 10 11 2
		A questo punto il 15 viene confrontato col 4, e nuovamente scambiato:
		6 4 15 10 11 2
		Alla fine della scansione avremo
		6 4 10 11 2 15
		Ora eseguiremo la scansione sul sotto array ottenuto ignorando l’ultimo elemento
		6 4 10 11 2
		Il 6 si scambierà con 4 ma non con il 10.  Quindi il 10 non si scambia con l’11, ma l’11 si scambia con il 2. Alla fine della seconda scansione con i suddetti scambi, avremo questa situazione
		4 6 10 2 11 15
		Procedendo così ad ogni scansione si posiziona almeno un elemento definitivo.
		Con un totale di 5 scansioni, l’array sarà ordinato.
		 */
	
	public static void main(String[] args) {
		
		int[] array = {1,7,5,8,1,3};
		

        for (int i = 0; i < array.length - 1; i++) {  
        	
            for (int j = 0; j < array.length - 1 - i; j++) {  
                if (array[j] > array[j + 1]) {
                	
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }


        System.out.println("Array ordinato:");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
	}
}
