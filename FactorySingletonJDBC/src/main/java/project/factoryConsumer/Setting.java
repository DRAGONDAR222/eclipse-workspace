package project.factoryConsumer;

import project.db.SingletonDAO;

import java.util.List;
import java.util.Scanner;

import project.dataExport.DataExport;

public class Setting {

    private static final SingletonDAO dao = SingletonDAO.getInstance();

    public static DataExport configureExport() {

        List<String> options = dao.getAvailableExportTypes();

        if (options.isEmpty()) {
            throw new RuntimeException("Nessun formato export disponibile nel DB");
        }

        System.out.println("Scegli formato di esportazione:");

        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ") " + options.get(i));
        }

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        if (choice < 1 || choice > options.size()) {
            throw new IllegalArgumentException("Scelta non valida");
        }

        String selectedType = options.get(choice - 1);

        String className = "project.dataExport." + selectedType + "Exporter";

        dao.closeConnection();
        
        return FactoryDataExport.getExporter(className);
    }
}
