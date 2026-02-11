package cartoleria;

public abstract class Cancelleria {
	String marca;
	String modello;
	double costo;
	double prezzo_vendita;
	
	public Cancelleria(String marca,String modello, double costo) {
		this.marca = marca;
		this.modello = modello;
		this.costo = costo;
		this.prezzo_vendita = this.costo * 2;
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

	public double getCosto() {
		return costo;
	}

	public void setCosto(double costo) {
		this.costo = costo;
	}

	public double getPrezzo_vendita() {
		return prezzo_vendita;
	}

	public void setPrezzo_vendita(double prezzo_vendita) {
		this.prezzo_vendita = prezzo_vendita;
	};
	
}
