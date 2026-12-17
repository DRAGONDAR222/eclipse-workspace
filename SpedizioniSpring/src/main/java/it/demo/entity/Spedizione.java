package it.demo.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "spedizione")
public class Spedizione {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String stato;
	
	@ManyToOne
	@JoinColumn(name = "destinazione_id", nullable = false)
	private Destinazione destinazione;


	@OneToMany(mappedBy = "spedizione", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Collo> colli =  new ArrayList<Collo>();
	
	public Spedizione() {
		// TODO Auto-generated constructor stub
	}
	
	public Spedizione(String stato, Destinazione destinazione) {
		setDestinazione(destinazione);
		setStato(stato);
	}
	
	public Spedizione(String stato, Destinazione destinazione, List<Collo> colli) {
		setDestinazione(destinazione);
		setStato(stato);
		setColli(colli);
	}
	
	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getStato() {
		return stato;
	}

	public void setStato(String stato) {
		this.stato = stato;
	}

	public Destinazione getDestinazione() {
		return destinazione;
	}

	public void setDestinazione(Destinazione destinazione) {
		this.destinazione = destinazione;
	}
	
	public List<Collo> getColli() {
		return colli;
	}

	public void setColli(List<Collo> colli) {
		this.colli.clear();
		if (colli != null) {
			for (Collo collo : colli) {
				this.addCollo(collo);
			}
		}
	}
	
	public void addCollo(Collo collo) {
		this.colli.add(collo);
		collo.setSpedizione(this);
	}
	
	public void removeCollo(Collo collo) {
		this.colli.remove(collo);
		collo.setSpedizione(null);
	}

	
	@Override
	public String toString() {
		return "Spedizione [id=" + id + ", stato=" + stato + ", destinazione=" + destinazione + ", colli=" + colli
				+ "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(colli, destinazione, id, stato);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Spedizione other = (Spedizione) obj;
		return Objects.equals(colli, other.colli) && Objects.equals(destinazione, other.destinazione)
				&& Objects.equals(id, other.id) && Objects.equals(stato, other.stato);
	}

	
	
	
	
}
