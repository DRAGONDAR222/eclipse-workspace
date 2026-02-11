package reportAziende;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DAOReport {

	
	public static double getTotaleStipendiMensili() {

	    String sqlCalcolo = "SELECT SUM(salario_mensile) FROM impiegati";

	    String sqlUpdate =
	        "UPDATE report_valori SET valore = ? " +
	        "WHERE descrizione = 'TotaleStipendiMensili'";
	    try (Connection conn = AziendaDB.getConnection()) {
	        PreparedStatement ps1 = conn.prepareStatement(sqlCalcolo);
	        ResultSet rs = ps1.executeQuery();

	        double totale = 0;

	        if (rs.next()) {
	            totale = rs.getDouble(1);
	        }

	        PreparedStatement ps2 = conn.prepareStatement(sqlUpdate);
	        ps2.setDouble(1, totale);
	        ps2.executeUpdate();

	        return totale;

	    } catch (SQLException e) {
	        throw new RuntimeException(e);
	    }
	}

	
	public static int getNumImpiegatiConBonus() {

	    String sqlCalcolo =
	        "SELECT COUNT(*) FROM impiegati WHERE bonus_annuale > 0";

	    String sqlUpdate =
	        "UPDATE report_valori SET valore = ? " +
	        "WHERE descrizione = 'NumImpiegatiConBonus'";

	    try (Connection conn = AziendaDB.getConnection()) {
	        PreparedStatement ps1 = conn.prepareStatement(sqlCalcolo);
	        ResultSet rs = ps1.executeQuery();

	        int numero = 0;

	        if (rs.next()) {
	            numero = rs.getInt(1);
	        }

	        PreparedStatement ps2 = conn.prepareStatement(sqlUpdate);
	        ps2.setInt(1, numero);
	        ps2.executeUpdate();

	        return numero;

	    } catch (SQLException e) {
	        throw new RuntimeException(e);
	    }
	}

	
	
	public static boolean checkRangeStipendio(int matricola) {

	    String sql =
	        "SELECT i.salario_mensile, m.stipendio_min, m.stipendio_max " +
	        "FROM impiegati i " +
	        "JOIN mansioni m ON i.mansione_id = m.id " +
	        "WHERE i.matricola = ?";

	    try (Connection conn = AziendaDB.getConnection()) {
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setInt(1, matricola);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            double salario = rs.getDouble("salario_mensile");
	            double min = rs.getDouble("stipendio_min");
	            double max = rs.getDouble("stipendio_max");

	            return salario >= min && salario <= max;
	        }

	    } catch (SQLException e) {
	        throw new RuntimeException(e);
	    }

	    return false;
	}

}
