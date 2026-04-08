package it.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Indirizzo {

	@Id
	Integer indirizzo;	
	String via;
	Integer cap;
	String citta;
	String provincia;
	
	public Indirizzo(Integer indirizzo, String via, Integer cap, String citta, String provincia) {
		super();
		this.indirizzo = indirizzo;
		this.via = via;
		this.cap = cap;
		this.citta = citta;
		this.provincia = provincia;
	}
	@Override
	public String toString() {
		return "Indirizzo [indirizzo=" + indirizzo + ", via=" + via + ", cap=" + cap + ", citta=" + citta
				+ ", provincia=" + provincia + "]";
	}
	public Integer getIndirizzo() {
		return indirizzo;
	}
	public void setIndirizzo(Integer indirizzo) {
		this.indirizzo = indirizzo;
	}
	public String getVia() {
		return via;
	}
	public void setVia(String via) {
		this.via = via;
	}
	public Integer getCap() {
		return cap;
	}
	public void setCap(Integer cap) {
		this.cap = cap;
	}
	public String getCitta() {
		return citta;
	}
	public void setCitta(String citta) {
		this.citta = citta;
	}
	public String getProvincia() {
		return provincia;
	}
	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

}
