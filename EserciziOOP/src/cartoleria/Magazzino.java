package cartoleria;

import java.util.ArrayList;

import azienda.Impiegato;

public class Magazzino {

	ArrayList<Cancelleria> articoli;
	String nome;
	
	public Magazzino(String nome) {
		this.articoli = new ArrayList<Cancelleria>();
		this.nome = nome;
	};
	
	@Override
	public String toString() {
		//return "Magazzino [nome=" + nome + ", articoli=" + articoli.toString() + "]";
		
		String s = "Nome magazzino: " + nome + "\n";
		
		for (Cancelleria articolo : articoli) {
			s += articolo.toString() + "\n";
		}
		
		return s;
	}
	
	public ArrayList<Cancelleria> getArticoli() {
		return articoli;
	}

	public void setArticoli(ArrayList<Cancelleria> articoli) {
		this.articoli = articoli;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double costiTotali() {
		double sum = 0;
		
		for (Cancelleria articolo : articoli) {
			sum += articolo.costo;
		}
		
		return sum;
	}
	
	public double ricaviTotali() {
		double sum = 0;
		
		for (Cancelleria articolo : articoli) {
			sum += articolo.prezzo_vendita;
		}
		
		return sum;
	}
	
	
	public void scaricaMagazzino() {
	    this.setArticoli(new ArrayList<Cancelleria>());
	}

	public Cancelleria ricercaArticolo(String marca, String modello) {
	    for (Cancelleria articolo : articoli) {
	        if (articolo.getMarca().equals(marca) &&
	            articolo.getModello().equals(modello)) {
	            
	            return articolo;
	        }
	    }
	    return null;
	}
	
	public ArrayList<Cancelleria> ordina(){
		ArrayList<Cancelleria> articoli_ordinati = new ArrayList<>(this.getArticoli());

		for (int i = 0; i < articoli_ordinati.size() - 1; i++) {
		    for (int j = 0; j < articoli_ordinati.size() - 1 - i; j++) {
		        if (articoli_ordinati.get(j).getPrezzo_vendita() > articoli_ordinati.get(j + 1).getPrezzo_vendita()) {
		            Cancelleria temp = articoli_ordinati.get(j);
		            articoli_ordinati.set(j, articoli_ordinati.get(j + 1));
		            articoli_ordinati.set(j + 1, temp);
		        }
		    }
		}

		return articoli_ordinati;

	}

	
	
	
	
}
