package day3;


class book {
	String aname;
	int age;
	String place;
	book(String aname,int age,String place)
	{
		this.aname=aname;
		this.age=age;
		this.place=place;
		
	}
	
}
public class Author extends book
{
	Author(String aname, int age, String place) {
		super(aname, age, place);
	}
	String name="hello";
	double price=1900;
	public static void main(String[] args)
	{
		Author a = new Author("upgrade",19,"Hyd");
		System.out.println("name: "+a.aname+" \n place: "+a.place+"\n age: "+a.age);
		System.out.println(a.name+" "+a.price);
		
	}
}
