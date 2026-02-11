package arcaDiNoe;

public class Airone extends Volatile {
	
	String specie;
	
	public Airone(String specie) {
		super(specie);
	}

	@Override
	public String verso() {
		return "CIPPPPP!!!!";
	}
	
	public String toString() {
		return super.toString() + this.verso();
	}
	
}


