package Opps;

class Employee{
	String name="Praddy";
	int salary=25000;
	
}
public class Inher extends Employee
{
	int bonus=2000;
	int tt;
	Inher(int salary,int bonus)
	{
		this.salary=salary;
		this.bonus=bonus;
	}
	void calculateTotl(int salary,int bonus)
	{
		tt=salary+bonus;
		
	}
	public static void main(String[] args) {
		Inher i = null;
		System.out.println();
	}
}

