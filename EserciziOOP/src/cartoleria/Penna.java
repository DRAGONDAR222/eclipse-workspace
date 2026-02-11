package cartoleria;

public class Penna extends Cancelleria{

	String colore;	
	
	public Penna(String marca, String modello, double costo, String colore) {
		super(marca, modello, costo);
		this.colore = colore;
	}

	public String getColore() {
		return colore;
	}

	@Override
	public String toString() {
		return "Penna [colore=" + colore + "]";
	}

	public void setColore(String colore) {
		this.colore = colore;
	};

}
