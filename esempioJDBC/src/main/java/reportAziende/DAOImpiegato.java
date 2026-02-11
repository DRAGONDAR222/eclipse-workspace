package reportAziende;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAOImpiegato {

    public static boolean inserisciImpiegato( int matricola, String nome, double salario_mensile, double bonus_annuale, Integer mansione) {

        String sql = "INSERT INTO impiegati (matricola, nome, salario_mensile, bonus_annuale, mansione_id) VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = AziendaDB.getConnection(); // classe db nel package
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, matricola);
            ps.setString(2, nome);
            ps.setDouble(3, salario_mensile);
            ps.setDouble(4, bonus_annuale);
            ps.setInt(5, mansione);
            

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {

            System.err.println("Errore inserimento: " + e.getMessage());
            throw new RuntimeException("Erroe inserimetno", e);
        }
    }
    public static boolean inserisciImpiegato(int matricola, String nome, double salario_mensile, double bonus_annuale) {
        return inserisciImpiegato(matricola, nome, salario_mensile, bonus_annuale, null);
    }
    
    
    public static ArrayList<Impiegato> visualizzaImpiegati() {
        ArrayList<Impiegato> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM impiegati WHERE mansione_id IS NOT NULL";
        
        try {
            Connection conn = AziendaDB.getConnection(); 
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {   // popolo la lista dinamicamente
                int matricola = rs.getInt("matricola");
                String nome = rs.getString("nome");
                double salario_mensile = rs.getDouble("salario_mensile");
                double bonus_annuale = rs.getDouble("bonus_annuale");
                Integer mansione = rs.getInt("mansione_id"); // può essere null
                
                Impiegato i = new Impiegato(matricola, nome, salario_mensile, bonus_annuale, mansione);
                lista.add(i);
            }
            
        } catch (SQLException e) {
            System.err.println("Errore selezione: " + e.getMessage());
            throw new RuntimeException("Errore selezione", e);
        }
        
        return lista;
    }
}
    
