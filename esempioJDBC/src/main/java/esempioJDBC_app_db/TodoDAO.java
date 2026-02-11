package esempioJDBC_app_db;

import java.sql.*;
import java.util.ArrayList;

public class TodoDAO {

    public static boolean inserisciTask(String task) {

        String sql = "INSERT INTO todolist (task) VALUES (?)";

        try {
            Connection conn = DB.getConnection(); // classe db nel package
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, task);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {

            System.err.println("Errore inserimento: " + e.getMessage());
            throw new RuntimeException("Erroe inserimetno", e);
        }
    }
    
    public static boolean cancellaTask(int id) {

        String sql = "DELETE FROM todolist WHERE id = ?";

        try {
        	Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);  
            
            return ps.executeUpdate() == 1; 

        } catch (SQLException e) {
            System.err.println("Errore cancellazione: " + e.getMessage());
            return false;
        }
    }

    
    public static ArrayList<Todo> selectAll() {
    	
    	ArrayList<Todo> lista = new ArrayList<>();
    	 
    	String sql = "select * from todolist";
    	
    	try {
            Connection conn = DB.getConnection(); 
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();  // eseguo la query
            
            while (rs.next()) {   // popolo la lista dinamicamente

                int id = rs.getInt("id");
                String task = rs.getString("task");
                boolean done = rs.getBoolean("done");

                Todo t = new Todo(id, task, done);

                lista.add(t);
            }
            
    	}catch (SQLException e) {

            System.err.println("Errore: " + e.getMessage());
            throw new RuntimeException("Erroe: ", e);
    	
    	}
		return lista;
    }
}
