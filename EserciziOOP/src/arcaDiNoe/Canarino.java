package arcaDiNoe;

public class Canarino extends Volatile {
		
		String specie;
		
		public Canarino(String specie) {
			super(specie);
		}

		@Override
		public String verso() {
			return "cip";
		}
		
		public String toString() {
			return super.toString() + this.verso();
		}
		
	}
