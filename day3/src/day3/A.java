package day3;

 class B {
	

	int a=10;
	void display()
	{
		System.out.println("Hello from A");
	}
	

}

public class A extends B
{
	public static void main(String args[])
	{
		
		 B b=new B();
		 b.display();
		 System.out.println(b.a);
		 
	}
	
}