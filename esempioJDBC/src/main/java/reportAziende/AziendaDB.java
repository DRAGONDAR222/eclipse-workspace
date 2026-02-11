package reportAziende;
import java.sql.*;


public class AziendaDB {

	    private static final String URL = "jdbc:postgresql://localhost:5432/azienda";
	    private static final String USER = "postgres";
	    private static final String PASS = "postgres";

	    public static Connection getConnection() {

	        try {
	            return DriverManager.getConnection(URL, USER, PASS);
	        } catch (SQLException e) {
	            System.err.println("Errore connessione DB: " + e.getMessage());
	            return null;
	        }
	    }
}
