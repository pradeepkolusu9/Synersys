package EXCEP;

public class Delay {
	 public static void main(String[] args) throws Exception{
		for(int i =0;i<=4;i++)
		{
			System.out.println(i);
			Thread.sleep(2000);
		}
	}

}
