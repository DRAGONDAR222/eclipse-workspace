package traghetto;

import java.util.ArrayList;

public class Moto extends Veicolo{

	public Moto(String targa, ArrayList<Persona> a_bordo) {
		super(targa, a_bordo);
		// TODO Auto-generated constructor stub
	}
	
	public void setA_bordo(ArrayList<Persona> a_bordo) {
		if (a_bordo.size() > 2) {
			throw new IllegalArgumentException("Una moto può contenere al massimo 2 persone.");
		} else if (a_bordo.size() < 1) {
			throw new IllegalArgumentException("Deve esserci almeno un conducente");
		}
		this.a_bordo = a_bordo;
	}
	
	@Override
	public double calcolaTariffa() {
		double sum = 3.5;
		
		for (Persona persona : a_bordo) {
			sum += persona.calcolaTariffa();
		}
		
		return sum;
	}
}
