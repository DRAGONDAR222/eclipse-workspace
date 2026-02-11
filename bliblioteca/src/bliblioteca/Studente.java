package bliblioteca;

import java.util.List;

public class Studente extends Utente {
	
	boolean fuoriCorso;
	int sconto;
	public Studente(int id, String nome, String cognome, Tessera tessera, List<Prestito> prestiti, boolean fuoriCorso,
			int sconto) {
		super(id, nome, cognome, tessera, prestiti);
		this.fuoriCorso = fuoriCorso;
		this.sconto = sconto;
	}

	@Override
	public double calcolaSconto() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	

}
