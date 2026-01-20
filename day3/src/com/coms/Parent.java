package com.coms;

class p1{
	public void  feature1()
	{
		System.out.println("oldest");
	}

}
class p2 extends p1
{
	public void  feature2()
	{
		System.out.println("new feature added ");
	}
	public void  feature1()
	{
		System.out.println("updated");
	}
}
public class Parent extends p2
{
	public static void main(String[] args) {
		/*p1 p= new p1();
		p.feature1();*/
		new Parent().feature1();
		
	}
}

