package ro.emanuel.tema2.pojo;

public class Magazin {
	private int id;
	private String nume;
	private int price;
	private String category;
	
	public Magazin(int id, String nume, int price, String category) {
		super();
		this.id = id;
		this.nume = nume;
		this.price = price;
		this.category = category;
	}
	
	public Magazin( String nume, int price, String category) {
		this.nume = nume;
		this.price = price;
		this.category = category;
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
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	

}
