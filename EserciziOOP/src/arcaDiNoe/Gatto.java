package arcaDiNoe;

public class Gatto extends Terrestre {
	
	String specie;
	
	public Gatto(String specie) {
		super(specie);
	}

	@Override
	public String verso() {
		return "miao";
	}
	
	public String toString() {
		return super.toString() + this.verso();
	}
	
}