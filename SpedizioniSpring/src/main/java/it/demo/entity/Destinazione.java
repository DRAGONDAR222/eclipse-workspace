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
@Table(name = "destinazione")
public class Destinazione {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String denominazione;
	
	@OneToMany(mappedBy = "destinazione", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Spedizione> spedizioni = new ArrayList<Spedizione>();

	public Destinazione() {
		// TODO Auto-generated constructor stub
	}
	
	
	public Destinazione(String denominazione, List<Spedizione> spedizioni) {
		super();
		this.setDenominazione(denominazione);
		this.setSpedizioni(spedizioni);
		
	}
	
	public Destinazione(String denominazione) {
		super();
		this.setDenominazione(denominazione);
	}


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDenominazione() {
		return denominazione;
	}

	public void setDenominazione(String denominazione) {
		this.denominazione = denominazione;
	}

	public List<Spedizione> getSpedizioni() {
		return spedizioni;
	}

	public void setSpedizioni(List<Spedizione> spedizioni) {
		this.spedizioni.clear();
		if (spedizioni != null) {
			for (Spedizione spedizione : spedizioni) {
				this.addSpedizione(spedizione);
			}
		}
	}
	
	public void addSpedizione(Spedizione spedizione) {
		this.spedizioni.add(spedizione);
		spedizione.setDestinazione(this);
	}
	
	public void removeSpedizione(Spedizione spedizione) {
		this.spedizioni.remove(spedizione);
		spedizione.setDestinazione(null);
	}
	
	
}
