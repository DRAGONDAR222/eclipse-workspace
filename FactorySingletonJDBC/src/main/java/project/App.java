package project;

import project.factoryConsumer.Setting;
import project.factoryConsumer.Statistiche;
import project.dataExport.DataExport;

public class App {

    public static void main(String[] args) {

        DataExport exporter = Setting.configureExport();
        Statistiche stat = new Statistiche(exporter);
        stat.esportaCategorie();
        stat.esportaCitta();
        System.out.println("Esportazione completata!");
    }
}