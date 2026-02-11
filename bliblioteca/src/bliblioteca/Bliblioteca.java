package bliblioteca;

import java.util.List;

public class Bliblioteca {

	String nome;
	String località;
	List<Utente> iscritti;
	List<Pubblicazione> catalogo;
	public Bliblioteca(String nome, String località, List<Utente> iscritti, List<Pubblicazione> catalogo) {
		super();
		this.nome = nome;
		this.località = località;
		this.iscritti = iscritti;
		this.catalogo = catalogo;
	}
	
	public void registraNuovoUtente(Utente ut) {
		this.iscritti.add(ut);
		ut.setTessera(new Tessera());
	}
	
	public void registraNuovaPubblicazione(Pubblicazione pub){
		
		}
	
	public void presta(String codicePub, int idUt) {
		
	}
	
	public void riconsegna(String codicePub, int idUt) {
		
	}
	
	public Utente getUtente(int idUt) {
		return null;
		
	}

	public Pubblicazione getPubblicazione(String codicePub) {
		return null;
	}
}
	
	