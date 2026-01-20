package day2;
import java.util.*;

public class methods {
	public static int add(int x,int y)
	{
		x=x+y;
		return x;
	}

	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int sum=add(a,b);
		System.out.println(sum);
		
		
	}
}
