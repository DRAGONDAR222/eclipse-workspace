package traffico;

import java.util.ArrayList;

public class Main2 {

	public static void main(String[] args) {

	Traffico t = new Traffico();
	t.setComposizioneAria(700);
	
	
	ArrayList<Automobile> result1 = (ArrayList<Automobile>) Automobile.filtra(t.getAutomobili(), t.getP());
	System.out.println("result:");
	result1.forEach(a -> {System.out.println(a);});
	}

}
