package gestioneUtenti;

import java.sql.*;
import java.util.ArrayList;


public class UtentiDAO {
	
    public static boolean registraUtente(Utente u) {


        String sql = "INSERT INTO utenti (username, nome, cognome, password, anno_nascita)"
    		+ 		 " VALUES (?, ?, ?, ?, ?) ";

        try {
            Connection conn = UtentiDB.getConnection(); // classe db nel package
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getNome());
            ps.setString(3, u.getCognome());
            ps.setString(4, u.getPassword());
            ps.setInt(5, u.getAnno());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {

            System.err.println("Errore inserimento: " + e.getMessage());
            throw new RuntimeException("Erroe inserimetno", e);
        }
    }
    
    public static boolean login(String username, String password) {
    	
    	String sql= "select * from utenti where username = ? and password = ?";
    	
        try {
        	Connection conn = UtentiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);  
            ps.setString(2, password); 
                        
            ResultSet rs = ps.executeQuery();
            return rs.next();  // true se lo username esiste
            
        } catch (SQLException e) {
            System.err.println("Errore login: " + e.getMessage());
            return false;
        }    	
    }

    
    public static boolean modificaPassword(String username, String password) {
    	
    	String sql = "update utenti set password = ? where username = ?";
    	
        try {
        	Connection conn = UtentiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, password);  
            ps.setString(2, username);
                        
            return ps.executeUpdate() == 1; 
            
        } catch (SQLException e) {
            System.err.println("Errore modifica: " + e.getMessage());
            return false;
        } 
    }
    
    
    public static boolean cancellaUtente(String username) {

        String sql = "DELETE FROM utenti WHERE username = ?";

        try {
        	Connection conn = UtentiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);  
            
            return ps.executeUpdate() == 1; 

        } catch (SQLException e) {
            System.err.println("Errore cancellazione: " + e.getMessage());
            return false;
        }
    }
    

    public static ArrayList<Utente> selectAll() {
    	
    	ArrayList<Utente> lista = new ArrayList<>();
    	 
    	String sql = "select * from utenti";
    	
    	try {
            Connection conn = UtentiDB.getConnection(); 
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();  // eseguo la query
            
            while (rs.next()) {   // popolo la lista dinamicamente

                String username = rs.getString("username");
                String nome = rs.getString("nome");
                String cognome = rs.getString("cognome");
                String password = rs.getString("password");
                int anno = rs.getInt("anno_nascita");
                

                Utente u = new Utente(username, nome, cognome, password, anno);

                lista.add(u);
            }
            
    	}catch (SQLException e) {

            System.err.println("Errore: " + e.getMessage());
            throw new RuntimeException("Erroe: ", e);
    	
    	}
		return lista;
    }
    
    
	
	
}
