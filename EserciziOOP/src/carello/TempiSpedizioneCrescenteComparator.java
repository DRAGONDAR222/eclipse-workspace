package carello;

import java.util.Comparator;
import carello.Prodotto; 

public class TempiSpedizioneCrescenteComparator implements Comparator<Prodotto>{

    @Override
    public int compare(Prodotto p1, Prodotto p2) {
        int confronto = Double.compare(p1.getGiorni_spedizione(), p2.getGiorni_spedizione());
        if (confronto != 0) {
            return confronto;
        }
        return p1.getId().compareTo(p2.getId());
    }
}
