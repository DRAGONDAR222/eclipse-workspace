package traghetto;

import java.util.ArrayList;

public class Tir extends Veicolo{
	
	int merce;

	public Tir(String targa, ArrayList<Persona> a_bordo, int merce) {
		super(targa, a_bordo);
		this.setMerce(merce);
	}
	
	public int getMerce() {
		return merce;
	}

	public void setMerce(int merce) {
		this.merce = merce;
	}

	public void setA_bordo(ArrayList<Persona> a_bordo) {
		if (a_bordo.size() > 3) {
			throw new IllegalArgumentException("Un tir può contenere al massimo 3 persone.");
		} else if (a_bordo.size() < 1) {
			throw new IllegalArgumentException("Deve esserci almeno un conducente");
		}
		this.a_bordo = a_bordo;
	}
	
	@Override
	public double calcolaTariffa() {
		double sum = 12.5;
		
		for (Persona persona : a_bordo) {
			sum += persona.calcolaTariffa();
		}
		
		sum += this.getMerce() * 0.5;
		
		return sum;
	}
}
