package streamProdotto;

public class Prodotto {

	Integer codice;
	String descrizione;
	String categoria;
	Integer quantità;
	boolean disponibilità;
	double prezzo;
	Integer sconto;
	public Prodotto(Integer codice, String descrizione, String categoria, Integer quantità, boolean disponibilità,
			double prezzo, Integer sconto) {
		super();
		this.codice = codice;
		this.descrizione = descrizione;
		this.categoria = categoria;
		this.quantità = quantità;
		this.disponibilità = disponibilità;
		this.prezzo = prezzo;
		this.sconto = sconto;
	}
	public double getPrezzo() {
		return prezzo;
	}
	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}

	@Override
	public String toString() {
		return "Prodotto [codice=" + codice + ", descrizione=" + descrizione + ", categoria=" + categoria
				+ ", quantità=" + quantità + ", disponibilità=" + disponibilità + ", prezzo=" + prezzo + ", sconto="
				+ sconto + "]";
	}
	public Integer getCodice() {
		return codice;
	}
	public void setCodice(Integer codice) {
		this.codice = codice;
	}
	public String getDescrizione() {
		return descrizione;
	}
	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public Integer getQuantità() {
		return quantità;
	}
	public void setQuantità(Integer quantità) {
		this.quantità = quantità;
	}
	public boolean isDisponibilità() {
		return disponibilità;
	}
	public void setDisponibilità(boolean disponibilità) {
		this.disponibilità = disponibilità;
	}
	public Integer getSconto() {
		return sconto;
	}
	public void setSconto(Integer sconto) {
		this.sconto = sconto;
	}
	
}
