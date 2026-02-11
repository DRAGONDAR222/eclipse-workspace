package reportAziende;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAOMansione {

    public static boolean inserisciMansione(String nome, double stipendio_min, double stipensio_max) {

        String sql = "INSERT INTO mansioni (id, nome, stipendio_min, stipendio_max) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = AziendaDB.getConnection(); // classe db nel package
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(2, nome);
            ps.setDouble(3, stipendio_min);
            ps.setDouble(4, stipensio_max);
            

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {

            System.err.println("Errore inserimento: " + e.getMessage());
            throw new RuntimeException("Erroe inserimetno", e);
        }
    }
    
    
    public static ArrayList<Mansione> visualizzaMansioni(){
        ArrayList<Mansione> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM mansioni";
        
        try {
            Connection conn = AziendaDB.getConnection(); 
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {   // popolo la lista dinamicamente
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                double stipendio_min = rs.getDouble("stipendio_min");
                double stipendio_max = rs.getDouble("stipendio_max");
                
                Mansione m = new Mansione(id, nome, stipendio_min, stipendio_max);
                lista.add(m);
            }        } catch (SQLException e) {
                System.err.println("Errore selezione: " + e.getMessage());
                throw new RuntimeException("Errore selezione", e);
            }
            
            return lista;
    	}
}
