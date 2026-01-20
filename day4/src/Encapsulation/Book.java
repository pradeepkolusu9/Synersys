package Encapsulation;

public class Book {
	static final String bookid="LAna-del-rei,Book-summer time sadness";
	private String tittle;
	private long price;
	public Book() {
		super();
	}
	public Book(String tittle) {
		super();
		this.tittle = tittle;
	}
	public Book(long price) {
		super();
		this.price = price;
	}
	public Book(String tittle, long price) {
		super();
		this.tittle = tittle;
		this.price = price;
	}
	public static String getBookid() {
		return bookid;
	}
	public long getPrice() {
		return price;
	}
	public void setPrice(long price) {
		this.price = price;
	}
	public String getTittle() {
		return tittle;
	}
	public void setTittle(String tittle) {
		this.tittle = tittle;
	}
	
	

}
