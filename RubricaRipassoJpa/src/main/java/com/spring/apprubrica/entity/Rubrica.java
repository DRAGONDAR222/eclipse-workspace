package com.spring.apprubrica.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "rubrica")
public class Rubrica {
	// Entità JPA che rappresenta una rubrica telefonica.
	// Contiene i contatti tramite una relazione OneToMany con cascade.

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nomeProprietario;
	private Integer annoCreazione;

	@OneToMany(mappedBy = "rubrica", cascade = CascadeType.ALL)
	private List<Contatto> contatti = new ArrayList<>();

	public Rubrica() {
		// Costruttore vuoto richiesto da JPA e da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public Rubrica(String nomeProprietario, Integer annoCreazione) {
		// Inizializza i campi richiamando i setter corrispondenti.
		// L'id resta null finché il database non lo genera.
		setId(null);
		setNomeProprietario(nomeProprietario);
		setAnnoCreazione(annoCreazione);
	}

	public Integer getId() {
		// Restituisce l'identificativo generato dal database.
		// È la chiave primaria della tabella rubrica.
		return id;
	}

	public void setId(Integer id) {
		// Imposta l'identificativo della rubrica.
		// In inserimento viene lasciato null e lo assegna Hibernate.
		this.id = id;
	}

	public String getNomeProprietario() {
		// Restituisce il nome del proprietario della rubrica.
		// È un campo obbligatorio controllato dal service.
		return nomeProprietario;
	}

	public void setNomeProprietario(String nomeProprietario) {
		// Imposta il nome del proprietario della rubrica.
		// Se resta vuoto il service lancia un errore 400.
		this.nomeProprietario = nomeProprietario;
	}

	public Integer getAnnoCreazione() {
		// Restituisce l'anno di creazione della rubrica.
		// È un campo obbligatorio controllato dal service.
		return annoCreazione;
	}

	public void setAnnoCreazione(Integer annoCreazione) {
		// Imposta l'anno di creazione della rubrica.
		// Deve essere un valore positivo.
		this.annoCreazione = annoCreazione;
	}

	public List<Contatto> getContatti() {
		// Restituisce la lista dei contatti della rubrica.
		// Il mapper la converte in una lista di DTO.
		return contatti;
	}

	public void setContatti(List<Contatto> contatti) {
		// Imposta la lista dei contatti della rubrica.
		// La relazione è gestita da Hibernate tramite mappedBy.
		this.contatti = contatti;
	}

	@Override
	public String toString() {
		// Unisce in una stringa i campi principali della rubrica.
		// Utile per log e debug durante l'esecuzione.
		return "Rubrica [id=" + id + ", nomeProprietario=" + nomeProprietario + ", annoCreazione=" + annoCreazione + "]";
	}
}
