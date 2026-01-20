package com.coms;

abstract class Abs2 {
	 abstract void send();
}
public class Abs extends Abs2
{
	public void send()
	{
		System.out.println("Abstraction");
	}
	public static void main(String[] args) {
		Abs2 a = new Abs();
		a.send();
	}
}