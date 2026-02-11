package traffico;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {

	public static void main(String[] args) {
		
		Predicate<Automobile> p1 = a -> a.getMarca().equals("Fiat");
		Predicate<Automobile> p2 = a -> a.getTarga()%2==0;
		Predicate<Automobile> p3 = a -> a.getTarga()%2!=0;
		
		List<Automobile> automobili = new ArrayList<>();

		automobili.add(new Automobile("Fiat", "Panda", 123, false));
		automobili.add(new Automobile("Fiat", "500", 456, true));
		automobili.add(new Automobile("Ford", "Focus", 178, true));
		automobili.add(new Automobile("Volkswagen", "Golf", 912, false));
		automobili.add(new Automobile("Fiat", "Tipo", 145, true));


		ArrayList<Automobile> result1 = (ArrayList<Automobile>) Automobile.filtra(automobili, p1);
		System.out.println("result 1:");
		result1.forEach(a -> {System.out.println(a);});
		
		ArrayList<Automobile> result2 = (ArrayList<Automobile>) Automobile.filtra(automobili, p2);
		System.out.println("result 2:");
		result2.forEach(a -> {System.out.println(a);});
		
		ArrayList<Automobile> result3 = (ArrayList<Automobile>) Automobile.filtra(automobili, p3);
		System.out.println("result 3:");
		result3.forEach(a -> {System.out.println(a);});
		
		
		
	}

}
