package day2;
import java.util.*;
public class Method3 {
	public  String name(int a,int b,String n1,String n2)
	{
		String name1="";
		if(a>b)
		{
			name1+=n1;
		}
		else
		{
			name1+=n2;
		}
		
		return name1;
	}
	{
		
	}

	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		String  n1= sc.nextLine();
		sc.nextLine();
		int b = sc.nextInt();
		sc.nextLine();
		String n2=  sc.nextLine();
		n2=new Method3().name(a,b,n1,n2);
		System.out.println("Highest Percentage student name :"+n2);
	}
}
