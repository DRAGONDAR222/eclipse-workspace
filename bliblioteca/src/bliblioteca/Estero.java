package bliblioteca;

import java.util.List;

public class Estero extends Utente {

	boolean minorenne;
	int sconto;
	public Estero(int id, String nome, String cognome, Tessera tessera, List<Prestito> prestiti, boolean minorenne,
			int sconto) {
		super(id, nome, cognome, tessera, prestiti);
		this.minorenne = minorenne;
		this.sconto = sconto;
	}
	@Override
	public double calcolaSconto() {
		// TODO Auto-generated method stub
		return 0;
	}
}
