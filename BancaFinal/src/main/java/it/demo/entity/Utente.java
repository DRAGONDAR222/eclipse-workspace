package it.demo.entity;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Utente {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idUtente;
	String nome;
	String cognome;
	@Column(unique = true, nullable = false)
	String mail;
	@Column(nullable = true)
	Integer telefono;
    @OneToOne
    @JoinColumn(name = "indirizzo_id") 
    private Indirizzo indirizzo;
    @OneToMany
    @JoinColumn(name = "movimento_id")
    private List<Movimento> movimenti;
    
    public List<Movimento> getMovimenti() {
		return movimenti;
	}

	public void setMovimenti(List<Movimento> movimento) {
		this.movimenti = movimento;
	}

	public List<ContoCorrente> getConti() {
		return conti;
	}

	public void setConti(List<ContoCorrente> conti) {
		this.conti = conti;
	}
	@ManyToMany(mappedBy = "utenti")
    private List<ContoCorrente> conti = new ArrayList<>();

	public Indirizzo getIndirizzo() {
		return indirizzo;
	}

	public void setIndirizzo(Indirizzo indirizzo) {
		this.indirizzo = indirizzo;
	}

	public Utente(String nome, String cognome, String mail, Integer telefono,
            Indirizzo indirizzo, List<ContoCorrente> conti, List<Movimento> movimenti) {
	  this.nome = nome;
	  this.cognome = cognome;
	  this.mail = mail;
	  this.telefono = telefono;
	  this.indirizzo = indirizzo;
	  this.conti = conti != null ? conti : new ArrayList<>();
	  this.movimenti = movimenti != null ? movimenti : new ArrayList<>();
	}
	
	public Utente() {
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public String toString() {
		return "Utente [idUtente=" + idUtente + ", nome=" + nome + ", cognome=" + cognome + ", mail=" + mail
				+ ", telefono=" + telefono + "]";
	}
	public Integer getIdUtente() {
		return idUtente;
	}
	public void setIdUtente(Integer idUtente) {
		this.idUtente = idUtente;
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
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public Integer getTelefono() {
		return telefono;
	}
	public void setTelefono(Integer telefono) {
		this.telefono = telefono;
	}

}
