package Dish;

public class Dishh {
	private int d_id;
	private double price;
	private String name;
	private String description;
	public Dishh(int d_id, double price, String name, String description) {
		super();
		this.d_id = d_id;
		this.price = price;
		this.name = name;
		this.description = description;
	}
	public int getD_id() {
		return d_id;
	}
	public void setD_id(int d_id) {
		this.d_id = d_id;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
}
