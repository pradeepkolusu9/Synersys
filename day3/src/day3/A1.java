package day3;

class B1 {
	int a;
	int b;
	public void display()
	{
		System.out.println("Hello from A!!");
	}
	
}
public class A1 extends B1
{
	int a1=10;
	int b1=12;
	
//	a1=10;
//	b1=12;
	public static void main(String args[])
	{
		
		B1 c= new B1();
		c.display();
		System.out.println(c.a+" "+c.b);
		A1 a2 = new A1();
		System.out.println(a2.a1+" "+a2.b1);

		
	}
}
