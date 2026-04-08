package project.factoryConsumer;

import java.util.List;

import project.dataExport.DataExport;
import project.db.SingletonDAO;

public class Statistiche {
	
	private static final SingletonDAO dao = SingletonDAO.getInstance(); 

	private DataExport exporter;
	
    public Statistiche(DataExport exporter) {
        this.exporter = exporter;
    }
    
    public void esportaCategorie() {
        List<String> categorie = dao.getAllCategories();
        exporter.export(categorie, "categorie.txt");
    }

    public void esportaCitta() {
        List<String> citta = dao.getAllCities();
        exporter.export(citta, "citta.txt");
    }
}