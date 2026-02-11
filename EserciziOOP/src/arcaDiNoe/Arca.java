package arcaDiNoe;

import java.util.ArrayList;

public class Arca {
	
	ArrayList<Animale> animali;
	
	public Arca() {
		this.setAnimali(new ArrayList<Animale>());
	}
	
	public ArrayList<Animale> getAnimali() {
		return animali;
	}

	public void setAnimali(ArrayList<Animale> animali) {
		this.animali = animali;
	}

	public void salva(Animale a) {
		this.animali.add(a);
	}
	
	public int getNumeroAnimali() {
		int result = 0;
		
		for (Animale animale : animali) {
			result += 1;
		}
		
		return result;
	}
	
	public String coro() {
		String result = "";
		
		for (Animale animale : animali) {
			result += animale.verso();
		}
		
		return result;
	}
	
	public String toString() {
		String result = "";
		
		for (Animale animale : animali) {
			result += animale.toString();
		}
		
		return result;
	}

}
