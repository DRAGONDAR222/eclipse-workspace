package project.db;

import java.sql.*;

public class DB {

    private static final String URL = "jdbc:postgresql://localhost:5432/factorysingleton";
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
