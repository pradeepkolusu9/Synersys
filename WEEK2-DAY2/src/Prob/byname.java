package Prob;

import java.util.Comparator;

public class byname implements Comparator{

	public int compare(Object o1,Object o2)
	{
		Employee v1 = (Employee)o1;
		Employee v2 = (Employee)o2;
		return (int)v1.salary;
	}
}
