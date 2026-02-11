package bliblioteca;

public class Libro extends Pubblicazione {

	int mora;

	public Libro(String codicePub, String titolo, String casaEditrice, int numCopie, double prezzoBase, int mora) {
		super(codicePub, titolo, casaEditrice, numCopie, prezzoBase);
		this.mora = mora;
	}

	@Override
	public double calcolaPrezzo(int nGiorniRit) {
		// TODO Auto-generated method stub
		return 0;
	}
	
}
