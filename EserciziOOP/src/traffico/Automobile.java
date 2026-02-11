package traffico;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Automobile {
	String marca;
	String modello;
	Integer targa;
	boolean euro5;
	
	public Automobile(String marca, String modello, Integer targa, boolean euro5) {
		super();
		this.marca = marca;
		this.modello = modello;
		this.targa = targa;
		this.euro5 = euro5;
	}

	public boolean isEuro5() {
		return euro5;
	}

	public void setEuro5(boolean euro5) {
		this.euro5 = euro5;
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

	public Integer getTarga() {
		return targa;
	}

	public void setTarga(Integer targa) {
		this.targa = targa;
	}
	
	@Override
	public String toString() {
		return "Automobile [marca=" + marca + ", modello=" + modello + ", targa=" + targa + ", euro5=" + euro5 + "]";
	}

	public static List<Automobile> filtra(List<Automobile> listaAutomobili, Predicate<Automobile> criterio){
	    List<Automobile> risultato = new ArrayList<>();

	    listaAutomobili.forEach(a -> {
	        if (criterio.test(a)) {
	            risultato.add(a);
	        }
	    });

	    return risultato;
	}
	
	
	
	
	
	
	
	
	
	
}
