package it.demo.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "collo")
public class Collo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String descrizione;
	private Integer pesoGr;
	
	@ManyToOne
	@JoinColumn(name = "spedizione_id", nullable = false)
	private Spedizione spedizione;
	
	public Collo() {
		// TODO Auto-generated constructor stub
	}
	

	public Collo(String descrizione, Integer pesoGr, Spedizione spedizione) {
		super();
		this.setDescrizione(descrizione);
		this.setPesoGr(pesoGr);
		this.setSpedizione(spedizione);
	}


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public Integer getPesoGr() {
		return pesoGr;
	}

	public void setPesoGr(Integer pesoGr) {
		this.pesoGr = pesoGr;
	}

	public Spedizione getSpedizione() {
		return spedizione;
	}

	public void setSpedizione(Spedizione spedizione) {
		this.spedizione = spedizione;
	}

	@Override
	public int hashCode() {
		return Objects.hash(descrizione, id, pesoGr, spedizione);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Collo other = (Collo) obj;
		return Objects.equals(descrizione, other.descrizione) && Objects.equals(id, other.id)
				&& Objects.equals(pesoGr, other.pesoGr) && Objects.equals(spedizione, other.spedizione);
	}

	@Override
	public String toString() {
		return "Collo [id=" + id + ", descrizione=" + descrizione + ", pesoGr=" + pesoGr + ", spedizione=" + spedizione
				+ "]";
	}
	
	

}
