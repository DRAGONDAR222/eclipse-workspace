package traghetto;

import java.util.ArrayList;

public class Auto extends Veicolo{
	
	TipoAuto tipo;

	public Auto(String targa, ArrayList<Persona> a_bordo, TipoAuto tipo) {
		super(targa, a_bordo);
		this.tipo = tipo;
	}
	
	public void setA_bordo(ArrayList<Persona> a_bordo) {
		if (a_bordo.size() > 5) {
			throw new IllegalArgumentException("Un'auto può contenere al massimo 5 persone.");
		} else if (a_bordo.size() < 1) {
			throw new IllegalArgumentException("Deve esserci almeno un conducente");
		}
		this.a_bordo = a_bordo;
	}
	
	@Override
	public double calcolaTariffa() {
		double sum = 0;
		if (this.getTipo() == TipoAuto.MINI) {
		    sum += 4;
		} else if (this.getTipo() == TipoAuto.STANDARD) {
		    sum += 5;
		} else {
			 sum += 8.5;
		}
		
		for (Persona persona : a_bordo) {
			sum += persona.calcolaTariffa();
		}
		
		return sum;
	}

	public TipoAuto getTipo() {
		return tipo;
	}
	
}
