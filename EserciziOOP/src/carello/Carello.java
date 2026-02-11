package carello;

import java.util.Comparator;
import java.util.HashSet;
import java.util.TreeSet;

public class Carello {

	HashSet<Prodotto> prodotti;
	
	public Carello() {
		this.prodotti = new HashSet<Prodotto>();
	}
	
	public void add(Prodotto p) {
		this.prodotti.add(p);
	}
	
	public void remove(Prodotto p) {
		this.prodotti.remove(p);
	}
	
	public double calcolaPrezzo() {
		double result = 0;
		for (Prodotto prodotto : prodotti) {
			result+= prodotto.getPrezzo();
		}
		return result;
	}
	
    // metodo privato generico
    private TreeSet<Prodotto> ordina(Comparator<Prodotto> comparator) {
        TreeSet<Prodotto> ordinati = new TreeSet<>(comparator);
        ordinati.addAll(prodotti);
        return ordinati;
    }
    
    // metodi pubblici che richiamano il privato
    public TreeSet<Prodotto> ordinaPrezzoCrescente() {
        return ordina(new PrezzoCrescenteComparator()); 
    }

    public TreeSet<Prodotto> ordinaTempiConsegnaCrescente() {
        return ordina(new TempiSpedizioneCrescenteComparator()); 
    }

    public Prodotto ottieniPiuCaro() {
    	return this.ordinaPrezzoCrescente().getLast();
    }
    
    public Prodotto ottieniMenoCaro() {
    	return this.ordinaPrezzoCrescente().getFirst();
    }

	
}
