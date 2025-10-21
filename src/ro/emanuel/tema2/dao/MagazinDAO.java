package ro.emanuel.tema2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import ro.emanuel.tema2.helpers.Tema2Helper;
import ro.emanuel.tema2.pojo.Magazin;

public class MagazinDAO {
	
	public static ArrayList<Magazin> getAll() throws SQLException{
		Connection conn = Tema2Helper.getConnection();
		Statement s = conn.createStatement();
		ArrayList<Magazin> rm = new ArrayList<>();
		String query = "select * from magazin";
		ResultSet rs = s.executeQuery(query);
		while(rs.next()) {
			int id = rs.getInt("id");
			String nume = rs.getString("nume");
			int price = rs.getInt("price");
			String category = rs.getString("category");
			Magazin m = new Magazin(id, nume, price, category);
			rm.add(m);
		}
		Tema2Helper.getConnection();
		return rm;
	}
	
	public static void createMagazin(Magazin magazin) throws SQLException{
		Connection conn = Tema2Helper.getConnection();
		String query = "insert into magazin(nume, price, category) values(?, ?, ?)";
		PreparedStatement ps = conn.prepareStatement(query);
		ps.setString(1, magazin.getNume());
		ps.setInt(2, magazin.getPrice());
		ps.setString(3, magazin.getCategory());
		ps.executeUpdate();
		Tema2Helper.closeConnection();
		
	}
	
	public static boolean deleteMagazin(int id) throws SQLException{
		Connection conn = Tema2Helper.getConnection();
		String deleteQuery = "delete from magazin where id = " + id;
		Statement st = conn.createStatement();
		int affectedRows = st.executeUpdate(deleteQuery);
		Tema2Helper.closeConnection();
		if(affectedRows > 0) {
			return true;
		} else {
			return false;
		}
	}
	
	public static void update(Magazin Lidl) throws SQLException{
		Connection conn = Tema2Helper.getConnection();
		String updateQuery = "update magazin set nume = ?, pice = ?, category = ? where id = ?";
		PreparedStatement ps = conn.prepareStatement(updateQuery);
		ps.setString(1, Lidl.getNume());
		ps.setInt(2, Lidl.getPrice());
		ps.setString(3, Lidl.getCategory());
		ps.executeUpdate();
		Tema2Helper.closeConnection();
	}
}
