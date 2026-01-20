package tostring;

public class Hashcode {
	int bid;
	double price;
	Hashcode(int bid,double price)
	{
		this.bid=bid;
		this.price= price;
		
	}
	public int hashCode()
	{
		int h1=bid;
		Double hc2=price;
		int hc=h1+(int)price;
		return hc;
		
	}
	public static void main(String[] args) {
		Hashcode h = new Hashcode(12,430.00);
		System.out.println(h.hashCode());
		
		
	}

}
