package ro.emanuel.tema2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import ro.emanuel.tema2.helpers.Tema2Helper;
import ro.emanuel.tema2.pojo.Avion;



public class AvionDAO {
	


	public static ArrayList<Avion> getAll() throws SQLException{
		
		//open connection to DB
		Connection conn = Tema2Helper.getConnection();
		
		//create statement
		Statement s = conn.createStatement();
		
		//execute the query
		ArrayList<Avion> ra = new ArrayList<Avion>();
		String query = "select * from avion";
		ResultSet rs = s.executeQuery(query);
		
		//process the result as ResultSet object
		while(rs.next()) {
			int id = rs.getInt("id");
			String nume = rs.getString("nume");
			int clasa = rs.getInt("clasa");
			String destinatia = rs.getString("destinatia");
			Avion a = new Avion(id, nume, clasa, destinatia);
			ra.add(a);
		}
		Tema2Helper.getConnection();
		return ra;
	}
	public static void createAvion(Avion avion) throws SQLException {
		Connection conn = Tema2Helper.getConnection();
		String query = "insert into avion(nume, clasa, destinatia) values(?, ?, ?)";
		PreparedStatement ps = conn.prepareStatement(query);
		ps.setString(1, avion.getNume());
		ps.setInt(2, avion.getClasa());
		ps.setString(3, avion.getDestinatia());
		ps.executeUpdate();
		Tema2Helper.closeConnection();
	}
	
	public static boolean deleteAvion(int id) throws SQLException {
		Connection conn = Tema2Helper.getConnection();
		String deleteQuery = "delete from avion where id = " + id;
		Statement st2 = conn.createStatement();
		int affectedRows = st2.executeUpdate(deleteQuery);
		Tema2Helper.closeConnection();
		if(affectedRows > 0) {
			return true;
		} else {
			return false;
		}
		
	}
	
	public static void update(Avion wizzAir) throws SQLException{
		Connection conn = Tema2Helper.getConnection();
		String updateQuery = "update avion set nume = ?, clasa = ?, destinatia = ? where id = ?";
		PreparedStatement p = conn.prepareStatement(updateQuery);
		p.setString(1, wizzAir.getNume());
		p.setInt(2, wizzAir.getClasa());
		p.setString(3, wizzAir.getDestinatia());
		p.setInt(4, wizzAir.getId());
		p.executeUpdate();
		Tema2Helper.closeConnection();
	}

}
