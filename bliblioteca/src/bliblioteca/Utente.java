package bliblioteca;

import java.util.List;

public abstract class Utente {

	int id;
	String nome;
	String cognome;
	Tessera tessera;
	List<Prestito> prestiti;
	
	public Utente(int id, String nome, String cognome, Tessera tessera, List<Prestito> prestiti) {
		super();
		this.id = id;
		this.nome = nome;
		this.cognome = cognome;
		this.tessera = tessera;
		this.prestiti = prestiti;
	}
	
	public Utente(int id, String nome, String cognome, List<Prestito> prestiti) {
		super();
		this.id = id;
		this.nome = nome;
		this.cognome = cognome;
		this.tessera = null;
		this.prestiti = prestiti;
	}
	
	public int getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public Tessera getTessera() {
		return tessera;
	}

	public void setTessera(Tessera tessera) {
		this.tessera = tessera;
	}

	public List<Prestito> getPrestiti() {
		return prestiti;
	}

	public void setPrestiti(List<Prestito> prestiti) {
		this.prestiti = prestiti;
	}

	public void aperturaPrestito(Pubblicazione p) {
		
	}
	
	public Prestito getPrestito(String codicePub) {
		return null;
	}
	
	public abstract double calcolaSconto();

}
