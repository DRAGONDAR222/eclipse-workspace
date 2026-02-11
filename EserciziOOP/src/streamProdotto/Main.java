package streamProdotto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;


public class Main {

	public static void main(String[] args) {
		
		ArrayList<Prodotto> catalogo = new ArrayList<Prodotto>();
		catalogo.add(new Prodotto(133, "latte", "alimentare", 100, true, 2.5, 0));
		catalogo.add(new Prodotto(134, "latte UHT", "alimentare", 0, false, 2.5, 0));
		catalogo.add(new Prodotto(113, "pomodori", "alimentare", 50, true, 1.5, 5));
		catalogo.add(new Prodotto(123, "libro", "media", 10, true, 10, 5));
		catalogo.add(new Prodotto(155, "maglietta", "abbigliamento", 20, true, 25, 10));
		catalogo.add(new Prodotto(184, "cd musicale", "media", 0, false, 12.5, 0));
		catalogo.add(new Prodotto(143, "smartphone", "elettronica", 80, true, 250, 10));
		catalogo.add(new Prodotto(144, "cuffie", "elettronica", 0, false, 250, 10));
		
		
		long numCat = catalogo.stream()
				.map(p -> p.getCategoria())
				.distinct()
				.count();

		List<String> categorieOrdinate = catalogo.stream()
				.map(p -> p.getCategoria())
				.distinct()
				.sorted()
				.collect(toList());
		
		List<String> nomiProdotti = catalogo.stream()
				.sorted((p1,p2) -> Double.compare(p2.getPrezzo(), p1.getPrezzo()))
				.map(p -> p.getDescrizione())
				.collect(toList());
				
		List<Prodotto> prodottiSconto = catalogo.stream()
				.sorted((p1,p2) -> Integer.compare(p1.getSconto(),p2.getSconto()))
				.collect(toList());
		
		Optional<Prodotto> piuScontato = catalogo.stream()
				.max((p1,p2) -> Integer.compare(p1.getSconto(), p2.getSconto()));
		
		Double sommaProdottiAlimentari = catalogo.stream()
				.filter(p -> "alimentare".equals(p.getCategoria()))
				.map(p -> p.getPrezzo())
				.reduce(0.0,(p1, p2) -> Double.sum(p1, p2));
		
		Optional<Prodotto> pInesistente = catalogo.stream()
				.filter(p -> "giocattoli".equals(p.getCategoria()))
				.findFirst();
		
		Optional<Prodotto> piuCaro = catalogo.stream()
				.filter(p -> "media".equals(p.getCategoria()))
				.max((p1,p2) -> Double.compare(p1.getPrezzo(), p2.getPrezzo()));
		
		List<Prodotto> prodottiNonDisponibili = catalogo.stream()
				.filter(p -> false == p.isDisponibilità())
				.collect(toList());
		
		
	}
}
