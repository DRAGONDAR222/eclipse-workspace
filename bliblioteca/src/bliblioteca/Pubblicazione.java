package bliblioteca;

public abstract class Pubblicazione {

	String codicePub;
	String titolo;
	String casaEditrice;
	int numCopie;
	double prezzoBase;
	public Pubblicazione(String codicePub, String titolo, String casaEditrice, int numCopie, double prezzoBase) {
		super();
		this.codicePub = codicePub;
		this.titolo = titolo;
		this.casaEditrice = casaEditrice;
		this.numCopie = numCopie;
		this.prezzoBase = prezzoBase;
	}
	
	public void incrementaNumCopie(int n) {
		
	}
	
	public void decrementaNumCopie(int n) {
		
	}
	
	public abstract double calcolaPrezzo(int nGiorniRit);
}
