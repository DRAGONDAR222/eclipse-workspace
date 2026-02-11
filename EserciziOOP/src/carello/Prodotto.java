package carello;

import java.util.Objects;

public class Prodotto {
	
	Integer id;
	String marca;
	String modello;
	double prezzo;
	int giorni_spedizione;

	public Prodotto(	
	Integer id,
	String marca,
	String modello,
	double prezzo,
	int giorni_spedizione) {
		this.setGiorni_spedizione(giorni_spedizione);
		this.setId(id);
		this.setMarca(marca);
		this.setModello(modello);
		this.setPrezzo(prezzo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(giorni_spedizione, id, marca, modello, prezzo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Prodotto other = (Prodotto) obj;
		return  id == other.id;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModello() {
		return modello;
	}

	public void setModello(String modello) {
		this.modello = modello;
	}

	public double getPrezzo() {
		return prezzo;
	}

	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}

	public int getGiorni_spedizione() {
		return giorni_spedizione;
	}

	public void setGiorni_spedizione(int giorni_spedizione) {
		this.giorni_spedizione = giorni_spedizione;
	}
}
