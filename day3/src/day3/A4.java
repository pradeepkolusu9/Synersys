package day3;
class A3 {

	A3()
	{
		this(12);
		System.out.println("Last \n"+12);	
	}
	A3(int a)
	{
		this(1,3.00f);
		System.out.println("middle");		
	}
	A3(int zx,float fy)
	{
		System.out.println("Strat");
		System.out.println("first");	
	}
	
}
public class A4 extends A3
{
	public static void main(String args[])
	{
		new A4();
	}
}

