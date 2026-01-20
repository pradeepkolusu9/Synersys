package day3;

public class Shoes {
	double price;
	String color;
	boolean avalibity;
	Shoes()
	{
		System.out.println("Welcome to my world");
	}
	public Shoes(double price,String color,boolean avalibity)
	{
		this.price=price;
		this.color=color;
		this.avalibity=avalibity;
	}
	public Shoes(double price,String color)
	{
		this.price=price;
		this.color=color;
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shoes s = new Shoes(123.00,"Black",true);
		System.out.println("Color "+s.color);
		
		Shoes s1= new Shoes(9000,"ogs");
		System.out.println(s1.price+" "+s1.color);

	}

}
