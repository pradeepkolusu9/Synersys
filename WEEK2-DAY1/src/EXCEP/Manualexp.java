package EXCEP;

public class Manualexp {
	 public static void main(String[] args) throws Exception {
		int a =10;
		int b=15;
		if(a>b)
		{
			throw new Exception("error");
		}
		try 
		{
			
		}
		catch(ArithmeticException e)
		{
			System.out.println("hwllp");
		}
	}

}
