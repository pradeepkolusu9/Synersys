package Hospitalms;

import java.util.ArrayList;
import java.util.List;

public class Doctor {

	User u;
	patinet p[];
	public Doctor(patinet[] p)
	{
		super();
		this.p=p;
	}
	public void displayDetails()
	{
		System.out.println("<---List of appointments--->");
		for(Object o:p)
		{
			System.out.println(o);
		}
	}
	

}
