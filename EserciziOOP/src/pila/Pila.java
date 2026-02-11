package pila;

import java.util.LinkedList;

public class Pila<E> {
	
	LinkedList<E> elementi;
	
	public Pila() {
		LinkedList<E> elementi = new LinkedList<E>();
	}
	
	public void add(E elemento) {
		elementi.add(elemento);
	}
	
	public E remove() {
		if (elementi.size() <=0) {
			throw new IllegalStateException("Pila vuota");
		}
		return  elementi.removeLast();
	}
}
