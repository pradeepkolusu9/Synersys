package Encapsulation;

public class Lanastock {

	public static void main(String[] args) {
		Book b = new Book();
		System.out.println(b.getBookid());
		b.setPrice(10000);
		b.setTittle("summer time sadness");
		System.out.println(b.getPrice()+" Title "+b.getTittle());
	}
}
