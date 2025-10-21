package ro.emanuel.tema2;

import java.sql.SQLException;
import java.util.ArrayList;

import ro.emanuel.tema2.dao.MagazinDAO;
import ro.emanuel.tema2.pojo.Magazin;

public class MainMagazin {

	public static void main(String[] args) throws SQLException {
		
		ArrayList<Magazin> magazine =  MagazinDAO.getAll() ;
		
		for(Magazin m : magazine) {
			System.out.println("ID:" + m.getId() + ", Numele produsului: " + m.getNume() + ", Pretul Produsului:" + m.getPrice() + ", Categoria Produsului:"
		+ m.getCategory());
		}
		Magazin x = new Magazin("CoCa_CoLa", 12, "Sucuri");
		MagazinDAO.createMagazin(x);
		
		boolean deleted = MagazinDAO.deleteMagazin(3);
		
		if(deleted == true) {
			System.out.println("Produsul a fost anulat!");
		} else {
			System.out.println("Produsul a fost adaugat!");
		}
		
		Magazin y = new Magazin(67, "Cutie de Suruburi", 12, "Metale");
		MagazinDAO.update(y);
	
	}
}



