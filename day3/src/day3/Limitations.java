package day3;

public class Limitations {
	int x=123;
	Limitations()
	{
		System.out.println("Limitations SKY is the limit!");
	}
	private Limitations(int x)
	{
		System.out.println("C"+x);
	}
	public static void main(String args[])
	{
		System.out.println("Implement?");
		new Limitations(2);
		
	}

}
