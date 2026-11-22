package project.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SingletonDAO {

    // --- Singleton instance ---
    private static SingletonDAO instance;

    // --- Connessione unica ---
    private Connection conn;

    // --- Costruttore privato ---
    private SingletonDAO() {
        conn = DB.getConnection(); // inizializza una sola connessione
        if (conn == null) {
            throw new RuntimeException("Impossibile connettersi al DB");
        }
    }

    // --- Metodo pubblico statico per ottenere l'istanza ---
    public static SingletonDAO getInstance() {
        if (instance == null) {
            instance = new SingletonDAO();
        }
        return instance;
    }


    public List<String> getAllCategories() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT description FROM Category";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(rs.getString("description"));
            }

        } catch (SQLException e) {
            System.err.println("Errore lettura categorie: " + e.getMessage());
            throw new RuntimeException(e);
        }

        return lista;
    }


    public List<String> getAllCities() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT cityName FROM City";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(rs.getString("cityName"));
            }

        } catch (SQLException e) {
            System.err.println("Errore lettura città: " + e.getMessage());
            throw new RuntimeException(e);
        }

        return lista;
    }
    
    public List<String> getAvailableExportTypes() {

        List<String> types = new ArrayList<>();
        String sql = "SELECT typename FROM exporttype";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                types.add(rs.getString("typename"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return types;
    }

    public void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("Errore chiusura connessione: " + e.getMessage());
        }
    }
}