package day2;
import java.util.*;

public class Loops{

	public  static char math(int x)
	{
		char a =(char)x;
		return a;
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int m =sc.nextInt();
		int n= sc.nextInt();
		//int a=sc.nextInt();
		int count=0;
		int res=0;
		/*4th question
		 * for(int i =m;i<=n;i++)
		{
			count+=i;
			
		}
		System.out.println(count);*/
		/* 3 question
		 for(int i =m+1;i<n;i++)
		{
			count+=i;
			
		}
		
		System.out.println(count);*/
		/*while(a!=0)
		{
			count=a%10;
			a/=10;
			res=res*10+count;
			
		}
		System.out.println(res);
		*/
		for(int i=m;i<=n;i++)
		{
			if(i%3==0 && i%5==0)
			{
				System.out.println(i+":it is a mupltiple of 3 and 5");
			}
		}
		
		
		
	}
}
