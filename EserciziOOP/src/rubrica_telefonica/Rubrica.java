package rubrica_telefonica;

import java.util.ArrayList;

public class Rubrica {
		
	ArrayList<Contatto> contatti;
	int grandezzaRubrica;
	
	public Rubrica(int grandezzaRubrica) {
		this.contatti = new ArrayList<>(grandezzaRubrica);
		this.grandezzaRubrica = grandezzaRubrica;
	
	}
	
	
	public ArrayList<Contatto> getContatti() {
		return contatti;
	}
	
	public int getGrandezzaRubrica() {
		return grandezzaRubrica;
	}

	
	public void inserisciContatto(Contatto c) {
		if (this.getContatti().size() < this.getGrandezzaRubrica()) {
			this.getContatti().add(c);
		}
	}
	
	public Contatto mostraContatto(int posizione) {
		if (posizione >= 0 && posizione < this.getContatti().size()) {
			return this.getContatti().get(posizione);
		} else {
			return null;
		}
	}
	
	public void stampaContatti() {
		String result = "Contatti: \n";
		
		for (Contatto contatto : contatti) {
			result += (contatto.toString() + "\n");
		}
		
		System.out.println(result);
	}
	
	public int mostraNumeroContatti() {
		return this.getContatti().size();
	}
	
	public int mostraPostiLiberi() {
		return this.getGrandezzaRubrica() - this.mostraNumeroContatti();
	}
	

	public Contatto cercaContatto(String nome) {
		for (Contatto contatto : contatti) {
			if (nome == contatto.getNome()) {
				return contatto;
			}
		}
		return null;
	}
	
	public Contatto cercaContatto(int numero) {
		for (Contatto contatto : contatti) {
			if (numero == contatto.getNumero()) {
				return contatto;
			}
		}
		return null;
	}
	
	
	
}
