package day1;
import java.util.*;
public class TypeCating {

	public static void main(String[] args) {
		
		;
		Scanner sc= new Scanner(System.in);
//		System.out.println(++a%2==0?"even":"odd");
//		System.out.println(a>b?a:b);
		//boolean res =a++ >b && ++b<a;
	//	System.out.println(a);
	//	System.out.println(b);
		//System.out.println(res);
		System.out.println("Enter the value of a :");
		int a=sc.nextInt();
		System.out.println("Enter the value of b :");
		int b=sc.nextInt();
		System.out.println("Menu \n 1.addition \n 2.subtraction \n 3.division \n 4.division");
		int choice =sc.nextInt();
		switch(choice)
		{
			case 1:
				System.out.println("Result :"+(a+b));
				break;
			case 2:
				System.out.println("Result :"+(a-b));
				break;
			case 3:
				System.out.println("Result :"+(a/b));
				break;
			case 4:
				System.out.println("Result :"+(a*b));
				break;
				
			
		}
		if(choice>4)
		{
			System.out.println("enter a valide number");
		}
		//Task 4
		/*if(a%4==0 ||a%100==0 || a%400==0)
		{
			System.out.println(a+":is leap Year");
		}
		else
		{
			System.out.println(a+":is not a leap Year");
		}*/
		
		
	}

}
