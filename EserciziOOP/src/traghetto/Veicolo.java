package traghetto;

import java.util.ArrayList;

public abstract class Veicolo implements Tariffabile {

	String targa;
	ArrayList<Persona> a_bordo;
	
	public Veicolo(String targa, ArrayList<Persona> a_bordo) {
		this.setA_bordo(a_bordo);
		this.setTarga(targa);
	}
	
	public String getTarga() {
		return targa;
	}

	public void setTarga(String targa) {
		this.targa = targa;
	}

	public ArrayList<Persona> getA_bordo() {
		return a_bordo;
	}

	public void setA_bordo(ArrayList<Persona> a_bordo) {
		this.a_bordo = a_bordo;
	}

	@Override
	public double calcolaTariffa() {
		// TODO Auto-generated method stub
		return 0;
	}

}
