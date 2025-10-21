package ro.emanuel.tema2;

import java.sql.SQLException;
import java.util.ArrayList;

import ro.emanuel.tema2.dao.AvionDAO;
import ro.emanuel.tema2.pojo.Avion;

public class MainAvion {

	public static void main(String[] args) throws SQLException{
		
		ArrayList<Avion> avioane = AvionDAO.getAll();
		
		//afisam lista tuturor bancilor
		for(Avion a : avioane) {
			System.out.println("ID:" + a.getId() + " Nume:" + a.getNume() + ", clasa:" + a.getClasa() + ", cu destinatia:" + a.getDestinatia() + ".");
		}
		Avion x = new Avion("Marin", 1 , "Bucuresti");
		AvionDAO.createAvion(x);
		
		boolean deleted = AvionDAO.deleteAvion(5);
		
		if(deleted == true) {
			System.out.println("Avionul se va anula pentru o perioada de timp!");
		} else {
			System.out.println("Avionul va decola in curand!");	
		}
		
		Avion y = new Avion(4 ,"Asy", 2, "Kyoto");
		AvionDAO.update(y);
		
	}

}
