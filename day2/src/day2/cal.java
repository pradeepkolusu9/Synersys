package day2;

public class cal {
	
	boolean x;

	public static void main(String[] args) {
		m1();
		
	}
	public static void m1()
	{
		System.out.println(new cal().x);
		new M2().m3();
		
	}

}
class M2
{
	private static int x=345;
	public static void m3()
	{
		System.out.println(x+" k");
	}
}
