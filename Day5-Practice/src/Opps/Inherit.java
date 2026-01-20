package Opps;

public class Inherit {
	String name;
	int rollno;
	int marks;
	Inherit(String name,int rollno,int marks)
	{
		this.name=name;
		this.rollno=rollno;
		this.marks=marks;
	}
	void display()
	{
		System.out.println("Name:"+name);
		System.out.println("rollno:"+rollno);
		System.out.println("marks:"+marks);
	}
	public static void main(String[] args) {
		Inherit h= new Inherit("Praddy", 97, 99);
		h.display();
	}

}
