package day4;

public class Car implements Interface{
	public static void main(String[] args) {
		Car c = new Car();
		c.m2();
		c.m3();
		//c.m1();
		
	}

	@Override
	public void m2() {
		System.out.println("Hello m2 this side?");
		
	}

	@Override
	public void m3() {
		System.out.println("m3 this side??");
	}
	

	/*public void m1()
	{
		System.out.println("here is m1");
	}*/

}
