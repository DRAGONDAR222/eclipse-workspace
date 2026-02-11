package bliblioteca;

import java.util.List;

public class Docente extends Utente {

	docEnum docenza;
	int sconto;
	public Docente(int id, String nome, String cognome, Tessera tessera, List<Prestito> prestiti) {
		super(id, nome, cognome, tessera, prestiti);
		// TODO Auto-generated constructor stub
	}
	@Override
	public double calcolaSconto() {
		// TODO Auto-generated method stub
		return 0;
	}
	
}
