package arcaDiNoe;

public class Cane extends Terrestre {
	
	String specie;
	
	public Cane(String specie) {
		super(specie);
	}

	@Override
	public String verso() {
		return "bau";
	}
	
	public String toString() {
		return super.toString() + this.verso();
	}
	
}
