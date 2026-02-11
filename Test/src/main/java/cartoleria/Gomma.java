package cartoleria;

public class Gomma extends Cancelleria {

	String dimensione;
	String forma;
	
	
	public Gomma(String marca, String modello, double costo, String dimensione, String forma) {
		super(marca, modello, costo);
		this.dimensione = dimensione;
		this.forma = forma;
	}


	public String getDimensione() {
		return dimensione;
	}


	public void setDimensione(String dimensione) {
		this.dimensione = dimensione;
	}


	public String getForma() {
		return forma;
	}


	public void setForma(String forma) {
		this.forma = forma;
	}


	@Override
	public String toString() {
		return "Gomma [dimensione=" + dimensione + ", forma=" + forma + "]";
	};

}
