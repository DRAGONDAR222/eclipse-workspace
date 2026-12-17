package it.demo.entity;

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
@Table(name = "universita")
public class Universita {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String nome;

	@OneToMany(mappedBy = "universita", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Studente> studenti = new ArrayList<>();

	public Universita() {
	}

	public Universita(String nome) {
		setNome(nome);
	}

	public Universita(String nome, List<Studente> studenti) {
		setNome(nome);
		setStudenti(studenti);
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Studente> getStudenti() {
		return studenti;
	}

	public void setStudenti(List<Studente> studenti) {
		this.studenti.clear();
		if (studenti != null) {
			for (Studente studente : studenti) {
				addStudente(studente);
			}
		}
	}

	public void addStudente(Studente studente) {
		this.studenti.add(studente);
		studente.setUniversita(this);
	}

	public void removeStudente(Studente studente) {
		this.studenti.remove(studente);
		studente.setUniversita(null);
	}
}
