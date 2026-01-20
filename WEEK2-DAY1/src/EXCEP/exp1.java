package EXCEP;

public class exp1 {
	public static void main(String[] args) {
		int a=12;
		int b;
		try
		{
			b=a/0;
		}
		catch(ArithmeticException e)
		{
			System.out.println("Exception is handled");
		}
		catch(Exception e)
		{
			System.out.println("Error");
		}
	}

}
