package traffico;

import java.util.ArrayList;
import java.util.Random;
import java.util.function.Predicate;

public class Traffico {

    ArrayList<Automobile> automobili;
    Integer composizioneAria;
    Predicate<Automobile> p;

    @Override
    public String toString() {
        return "Traffico [automobili=" + automobili +
               ", composizioneAria=" + composizioneAria +
               ", p=" + p + "]";
    }

    public Traffico() {
        Random r = new Random();

        ArrayList<Automobile> listaAuto = new ArrayList<>();
        listaAuto.add(new Automobile("Fiat", "Panda", 123, false));
        listaAuto.add(new Automobile("Fiat", "500", 456, true));
        listaAuto.add(new Automobile("Ford", "Focus", 178, true));
        listaAuto.add(new Automobile("Volkswagen", "Golf", 912, false));
        listaAuto.add(new Automobile("Fiat", "Tipo", 145, true));

        int nAuto = r.nextInt(1, 6);
        this.automobili = new ArrayList<>();
        for (int i = 0; i < nAuto; i++) {
            this.automobili.add(listaAuto.get(i));
        }

        this.composizioneAria = r.nextInt(360, 1000 + 1);

        ArrayList<Predicate<Automobile>> listaP = new ArrayList<>();
        listaP.add(a -> a.getTarga() % 2 == 0);
        listaP.add(a -> a.getTarga() % 2 != 0);

        int nP = r.nextInt(2);
        this.p = listaP.get(nP);
        
        if (this.automobili.size() > 3) {
        	this.setP(this.getP().negate());
        }
    }

    public void setAutomobili(ArrayList<Automobile> automobili) {
        this.automobili = automobili;
        if (this.automobili.size() > 3) {
        	this.setP(this.getP().negate());
        }
    }

    public void setComposizioneAria(Integer composizioneAria) {
        this.composizioneAria = composizioneAria;
    }

    public void setP(Predicate<Automobile> p) {
        this.p = p;
    }

    public ArrayList<Automobile> getAutomobili() {
        return automobili;
    }

    public Integer getComposizioneAria() {
        return composizioneAria;
    }

    public Predicate<Automobile> getP() {
        return p;
    }
}
