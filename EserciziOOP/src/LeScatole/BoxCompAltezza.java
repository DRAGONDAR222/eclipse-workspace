package LeScatole;

import java.util.Comparator;

public class BoxCompAltezza implements Comparator<Box>{
	
	@Override
	public int compare(Box b1, Box b2) {
		return Integer.compare(b1.getAltezza(), b2.getAltezza());
	}

	
}

