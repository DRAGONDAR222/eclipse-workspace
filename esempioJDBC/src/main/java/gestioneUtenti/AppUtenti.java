package gestioneUtenti;

import java.util.ArrayList;
import java.util.Scanner;


public class AppUtenti {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean continua = true;

        while (continua) {
            System.out.println("\n=== GESTIONE UTENTI ===");
            System.out.println("Scegli un'opzione:");
            System.out.println("1 - Registra nuovo utente");
            System.out.println("2 - Cancella utente");
            System.out.println("3 - Modifica password");
            System.out.println("4 - Login");
            System.out.println("5 - Mostra tutti gli utenti");
            System.out.println("0 - Esci");

            System.out.print("Scelta: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    // Registrazione nuovo utente
                    System.out.print("Username: ");
                    String username = scanner.nextLine();
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Cognome: ");
                    String cognome = scanner.nextLine();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();
                    System.out.print("Anno di nascita: ");
                    int anno = Integer.parseInt(scanner.nextLine());

                    Utente u = new Utente(nome, cognome, username, password, anno);

                    boolean ok = UtentiDAO.registraUtente(u);
                    if (ok)
                        System.out.println("SUCCESSO! Utente registrato.");
                    else
                        System.out.println("ERRORE! Impossibile registrare l'utente.");
                    break;

                case "2":
                    // Cancella utente
                    System.out.print("Inserisci l'username da cancellare: ");
                    String userDel = scanner.nextLine();
                    if (UtentiDAO.cancellaUtente(userDel))
                        System.out.println("Utente eliminato con successo.");
                    else
                        System.out.println("ERRORE! Nessun utente trovato con quell'username.");
                    break;

                case "3":
                    // Modifica password
                    System.out.print("Inserisci l'username: ");
                    String userMod = scanner.nextLine();
                    System.out.print("Inserisci la nuova password: ");
                    String newPass = scanner.nextLine();
                    if (UtentiDAO.modificaPassword(userMod, newPass))
                        System.out.println("Password modificata con successo.");
                    else
                        System.out.println("ERRORE! Impossibile modificare la password.");
                    break;

                case "4":
                    // Login
                    System.out.print("Username: ");
                    String loginUser = scanner.nextLine();
                    System.out.print("Password: ");
                    String loginPass = scanner.nextLine();
                    if (UtentiDAO.login(loginUser, loginPass))
                        System.out.println("Login effettuato con successo!");
                    else
                        System.out.println("ERRORE! Username o password errati.");
                    break;

                case "5":
                    // Mostra tutti gli utenti
                    StampaUtenti();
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

    public static void StampaUtenti() {
        ArrayList<Utente> lista = UtentiDAO.selectAll();
        System.out.println("\n=== Lista Utenti ===");
        
        if (lista.isEmpty()) {
            System.out.println("Nessun utente presente nel database.");
        } else {
            for (Utente u : lista) {
                System.out.println(u.toString());
            }
        }
    }
}
