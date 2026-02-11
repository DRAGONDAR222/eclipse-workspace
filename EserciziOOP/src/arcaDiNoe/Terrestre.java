package arcaDiNoe;

public abstract class Terrestre implements Animale {
	
	String specie;
	
	public Terrestre(String specie) {
		this.specie = specie;
	}
	
	public String categoria() {
		return "animale terrestre";
	}
	
	public String toString() {
		return "categoria: " + this.categoria() + "specie: " + this.getSpecie();
	}

	public String getSpecie() {
		return specie;
	}

	public void setSpecie(String specie) {
		this.specie = specie;
	}
	
	public abstract String verso();
}
