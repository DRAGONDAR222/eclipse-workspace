package esercizi_array;

import java.util.Iterator;

public class Esercizio_11 {
	
	/*
	 * Esercizio n. 11 (Fusione tra due array ordinati) Letti da tastiera 2 array di
	 * numeri interi, eseguire l’ordinamento col metodo precedente. Quindi creare un
	 * terzo array che abbia l’unione degli elementi e mantenga l'ordinamento. NB:
	 * se un elemento fosse presente in entrambi gli array, nel terzo array deve
	 * comparire una sola volta
	 */

		public static void main(String[] args) {
			int[] A = {1,4,2,5,6};
			int[] B = {3,5,9,8,1};
			
			int[] array = new int[A.length + B.length];
			
						
			for (int i = 0; i < A.length; i++) {
			    array[i] = A[i];
			}

			for (int i = 0; i < B.length; i++) {
				    boolean trovato = false;
				    for (int j = 0; j < A.length; j++) {
				        if (B[i] == array[j]) {
				            trovato = true;
				            break;
				        }
				    }
				    if (!trovato) {
				        array[A.length + 1] = B[i];
				    }
				}
			
			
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
