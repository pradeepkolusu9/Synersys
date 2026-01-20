package Encapsulation;

class car {
	//public Object display;
	public void display()
	{
		System.out.println("hello there");
	}
	public void add(int a,int b)
	{
		System.out.println(a+b);
		
	}

}
public class Dependen
{
	public static void main(String[] args) 
	{
		car c = new car();
		c.display();
		
		
	}
}
