package arcaDiNoe;

public abstract class Volatile {
	
	String specie;
	
	public Volatile(String specie) {
		this.specie = specie;
	}
	
	public String categoria() {
		return "animale volatile";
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