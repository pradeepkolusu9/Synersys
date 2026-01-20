package day2;
import java.util.*;
public class Calculator {
	int a;
	int b=10;
	public void m2(){
		System.out.println("Hell");
	}
	public Calculator(){
		super();
		System.out.println(" from cons...!!!");
	}
	
	
	public void display()
	{
		 
		System.out.println("Greetings");
	}
	public static void main(String[] args)
	{
		System.out.println("hello world");
		new Calculator().m2();	
		new Calculator().display();
		
	}
}
