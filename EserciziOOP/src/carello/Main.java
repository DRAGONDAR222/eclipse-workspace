package carello;

import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        // Creo prodotti usando il costruttore completo
        Prodotto p1 = new Prodotto(1, "Apple", "iPhone 15", 1200.0, 3);
        Prodotto p2 = new Prodotto(2, "Samsung", "Galaxy S24", 1000.0, 2);
        Prodotto p3 = new Prodotto(3, "Xiaomi", "Mi 14", 800.0, 5);

        // Creo il carrello
        Carello carrello = new Carello();

        // Aggiungo prodotti
        carrello.add(p1);
        carrello.add(p2);
        carrello.add(p3);

        // Calcolo prezzo totale
        System.out.println("Prezzo totale: " + carrello.calcolaPrezzo() + "€");

        // Ordino per prezzo crescente
        System.out.println("\nProdotti ordinati per prezzo:");
        TreeSet<Prodotto> perPrezzo = carrello.ordinaPrezzoCrescente();
        for (Prodotto p : perPrezzo) {
            System.out.println(p.getMarca() + " " + p.getModello() + " - " + p.getPrezzo() + "€");
        }

        // Ordino per tempi di consegna
        System.out.println("\nProdotti ordinati per tempi di spedizione:");
        TreeSet<Prodotto> perSpedizione = carrello.ordinaTempiConsegnaCrescente();
        for (Prodotto p : perSpedizione) {
            System.out.println(p.getMarca() + " " + p.getModello() + " - " + p.getGiorni_spedizione() + " giorni");
        }

        // Prodotto più caro e meno caro
        Prodotto caro = carrello.ottieniPiuCaro();
        Prodotto economico = carrello.ottieniMenoCaro();

        System.out.println("\nProdotto più caro: " + caro.getMarca() + " " + caro.getModello() + " - " + caro.getPrezzo() + "€");
        System.out.println("Prodotto meno caro: " + economico.getMarca() + " " + economico.getModello() + " - " + economico.getPrezzo() + "€");
    }
}
