package esempioJDBC_app;

import java.sql.*;

public class App {

	private static final String URL = "jdbc:postgresql://localhost:5432/accademia";
	private static final String USER = "postgres";
	private static final String PASS =	"postgres";
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String query="select * from persona where id = ?";
		try {
			Connection conn= DriverManager.getConnection(URL,USER,PASS);
			System.out.println("è conesso");
			PreparedStatement ps = conn.prepareStatement(query);
			
			ps.setInt(1, 1); //primo ?, valore = 1
			
			ResultSet rs= ps.executeQuery();
			
			while(rs.next()) {
				int id = rs.getInt("id");
				String nome=rs.getString("nome");
				
				System.out.println("id: "+ id + " nome: " + nome);
			}
		} catch (SQLException e) {
			System.out.println("Errore JDBC " +e.getMessage());
		}
	}

}
