package day2;

import java.util.Scanner;

public class method2 {
	public static int carea(int r)
	{
		return r*r;
	}
	
	public static int recarea(int l,int b)
	{
		return l*b;
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int rarea=carea(a);
		int carea=recarea(a,b);
		System.out.println(rarea+" "+carea);
	}

}
