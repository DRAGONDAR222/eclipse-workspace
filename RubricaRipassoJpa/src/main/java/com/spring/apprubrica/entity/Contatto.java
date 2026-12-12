package com.spring.apprubrica.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "contatto")
public class Contatto {
	// Entità JPA che rappresenta un contatto di una rubrica.
	// Nome e cognome non possono ripetersi nella stessa rubrica.

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nome;
	private String cognome;
	private String numero;
	private String gruppo;
	private LocalDate dataNascita;
	private boolean preferito;

	@ManyToOne
	@JoinColumn(name = "rubrica_id", nullable = false)
	private Rubrica rubrica;

	public Contatto() {
		// Costruttore vuoto richiesto da JPA e da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public Contatto(String nome, String cognome, String numero, String gruppo, LocalDate dataNascita, boolean preferito) {
		// Inizializza i campi richiamando i setter corrispondenti.
		// L'id e la rubrica vengono impostati dopo dal service.
		setId(null);
		setNome(nome);
		setCognome(cognome);
		setNumero(numero);
		setGruppo(gruppo);
		setDataNascita(dataNascita);
		setPreferito(preferito);
	}

	public Integer getId() {
		// Restituisce l'identificativo generato dal database.
		// È la chiave primaria della tabella contatto.
		return id;
	}

	public void setId(Integer id) {
		// Imposta l'identificativo del contatto.
		// In inserimento viene lasciato null e lo assegna Hibernate.
		this.id = id;
	}

	public String getNome() {
		// Restituisce il nome del contatto.
		// Insieme al cognome deve essere univoco nella rubrica.
		return nome;
	}

	public void setNome(String nome) {
		// Imposta il nome del contatto.
		// Se resta vuoto il service lancia un errore 400.
		this.nome = nome;
	}

	public String getCognome() {
		// Restituisce il cognome del contatto.
		// Insieme al nome deve essere univoco nella rubrica.
		return cognome;
	}

	public void setCognome(String cognome) {
		// Imposta il cognome del contatto.
		// Se resta vuoto il service lancia un errore 400.
		this.cognome = cognome;
	}

	public String getNumero() {
		// Restituisce il numero telefonico del contatto.
		// È una stringa per preservare eventuali zeri iniziali.
		return numero;
	}

	public void setNumero(String numero) {
		// Imposta il numero telefonico del contatto.
		// Se resta vuoto il service lancia un errore 400.
		this.numero = numero;
	}

	public String getGruppo() {
		// Restituisce il gruppo di appartenenza del contatto.
		// Se non specificato vale "default".
		return gruppo;
	}

	public void setGruppo(String gruppo) {
		// Imposta il gruppo di appartenenza del contatto.
		// Il service sostituisce i valori vuoti con "default".
		this.gruppo = gruppo;
	}

	public LocalDate getDataNascita() {
		// Restituisce la data di nascita del contatto.
		// È serializzata in JSON nel formato ISO yyyy-MM-dd.
		return dataNascita;
	}

	public void setDataNascita(LocalDate dataNascita) {
		// Imposta la data di nascita del contatto.
		// Il service non applica vincoli su questo campo.
		this.dataNascita = dataNascita;
	}

	public boolean isPreferito() {
		// Restituisce se il contatto è tra i preferiti.
		// Per default un nuovo contatto non è preferito.
		return preferito;
	}

	public void setPreferito(boolean preferito) {
		// Imposta lo stato di preferito del contatto.
		// Può essere cambiato tramite l'endpoint dedicato.
		this.preferito = preferito;
	}

	public Rubrica getRubrica() {
		// Restituisce la rubrica a cui appartiene il contatto.
		// Il mapper legge da qui l'id per il DTO.
		return rubrica;
	}

	public void setRubrica(Rubrica rubrica) {
		// Imposta la rubrica a cui appartiene il contatto.
		// Il service la recupera dal repository prima del salvataggio.
		this.rubrica = rubrica;
	}

	@Override
	public String toString() {
		// Unisce in una stringa i campi principali del contatto.
		// Utile per log e debug durante l'esecuzione.
		return "Contatto [id=" + id + ", nome=" + nome + ", cognome=" + cognome + ", numero=" + numero + ", gruppo="
				+ gruppo + ", preferito=" + preferito + "]";
	}
}
