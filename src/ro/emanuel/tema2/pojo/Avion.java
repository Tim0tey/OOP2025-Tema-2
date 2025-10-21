package ro.emanuel.tema2.pojo;

public class Avion {
	private int id;
	private String nume;
	private int  clasa;
	private String  destinatia;
	
	
	public Avion(int id, String nume, int clasa, String destinatia) {
		super();
		this.id = id;
		this.nume = nume;
		this.clasa = clasa;
		this.destinatia = destinatia;
	}
	
	public Avion( String nume, int clasa, String destinatia) {
		
		this.nume = nume;
		this.clasa = clasa;
		this.destinatia = destinatia;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getNume() {
		return nume;
	}


	public void setNume(String nume) {
		this.nume = nume;
	}


	public int getClasa() {
		return clasa;
	}


	public void setClasa(int clasa) {
		this.clasa = clasa;
	}


	public String getDestinatia() {
		return destinatia;
	}


	public void setDestinatia(String destinatia) {
		this.destinatia = destinatia;
	}
	
	
	

	

}
