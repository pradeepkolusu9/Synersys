package day2;
import java.util.*;
public class Method {
	public static int  math(int x)
	{
		int a =x%10;
		return a;
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();	
		int res1=math(a);
		System.out.println(res1);

	}
}