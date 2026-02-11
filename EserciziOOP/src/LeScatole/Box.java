package LeScatole;

import java.util.Objects;

public class Box implements Comparable<Box>{
	
	int altezza;
	int larghezza;
	int spessore;
	public int getAltezza() {
		return altezza;
	}
	public void setAltezza(int altezza) {
		this.altezza = altezza;
	}
	public int getLarghezza() {
		return larghezza;
	}
	public void setLarghezza(int larghezza) {
		this.larghezza = larghezza;
	}
	public int getSpessore() {
		return spessore;
	}
	public void setSpessore(int spessore) {
		this.spessore = spessore;
	}
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null || getClass() != obj.getClass()) return false;

	    Box other = (Box) obj;

	    return this.altezza == other.altezza &&
	           this.larghezza == other.larghezza &&
	           this.spessore == other.spessore;
	}

	@Override
	public int hashCode() {
	    return Objects.hash(altezza, larghezza, spessore);
	}
	
	@Override
    public int compareTo(Box other) {
		return Integer.compare(
				(this.getAltezza() * this.getLarghezza() * this.getSpessore()),
				(other.getAltezza() * other.getLarghezza() * other.getSpessore()));
	}
	
	public boolean fitsIn(Box other) {
		return this.compareTo(other) < 0;
	}
	
	
	

}
