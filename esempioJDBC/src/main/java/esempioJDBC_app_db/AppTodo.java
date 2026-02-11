package esempioJDBC_app_db;

import java.util.ArrayList;
import java.util.Scanner;

public class AppTodo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean continua = true;

        while (continua) {
            System.out.println("\n=== TODO APP ===");
            System.out.println("Scegli un'opzione:");
            System.out.println("1 - Inserisci nuovo task");
            System.out.println("2 - Cancella un task");
            System.out.println("3 - Mostra tutti i task");
            System.out.println("0 - Esci");

            System.out.print("Scelta: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.print("Inserisci il nuovo task: ");
                    String task = scanner.nextLine();

                    if (task.isBlank()) {
                        System.out.println("ATTENZIONE! Il task non può essere vuoto.");
                    } else {
                        boolean ok = TodoDAO.inserisciTask(task);
                        if (ok)
                            System.out.println("SUCCESSO! Task inserito correttamente.");
                        else
                            System.out.println("ERRORE! Impossibile inserire il task.");
                    }
                    break;

                case "2":
                    System.out.print("Inserisci l'ID del task da cancellare: ");
                    String idStr = scanner.nextLine();
                    try {
                        int id = Integer.parseInt(idStr);
                        boolean ok = TodoDAO.cancellaTask(id);
                        if (ok)
                            System.out.println("Task eliminato con successo.");
                        else
                            System.out.println("ERRORE! Nessun task trovato con quell'ID.");
                    } catch (NumberFormatException e) {
                        System.out.println("ATTENZIONE! Inserisci un numero valido.");
                    }
                    break;

                case "3":
                    StampaLista();
                    break;

                case "0":
                    System.out.println("Uscita dall'app. Ciao!");
                    continua = false;
                    break;

                default:
                    System.out.println("Scelta non valida, riprova.");
                    break;
            }
        }

        scanner.close();
    }

    public static void StampaLista() {
        ArrayList<Todo> data = TodoDAO.selectAll();
        System.out.println("\n=== Lista Task ===");
        for (Todo todo : data) {
            System.out.println(todo.toString());
        }
    }
}
