package day3;

public class Const {
	public void Const()
	{
		System.out.println("Hello non- static cam i access you ?");
	}
	public static void main(String args[])
	{
		new Const();/// cannot be accessed it is a method
		System.out.println("Now you can access it :");
		new Const().Const();
	}
}
