package carello;


import java.util.Comparator;
import carello.Prodotto;

public class PrezzoCrescenteComparator implements Comparator<Prodotto> {

    @Override
    public int compare(Prodotto p1, Prodotto p2) {
        int confronto = Double.compare(p1.getPrezzo(), p2.getPrezzo());
        if (confronto != 0) {
            return confronto;
        }
        return p1.getId().compareTo(p2.getId());
    }
}