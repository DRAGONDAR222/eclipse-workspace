package bliblioteca;

public class Rivista extends Pubblicazione {

	int mora;
	int statoUsura;
	public Rivista(String codicePub, String titolo, String casaEditrice, int numCopie, double prezzoBase, int mora,
			int statoUsura) {
		super(codicePub, titolo, casaEditrice, numCopie, prezzoBase);
		this.mora = mora;
		this.statoUsura = statoUsura;
	}
	@Override
	public double calcolaPrezzo(int nGiorniRit) {
		// TODO Auto-generated method stub
		return 0;
	}
	
}

