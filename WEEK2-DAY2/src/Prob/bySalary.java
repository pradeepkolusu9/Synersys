package Prob;

import java.util.Comparator;

public class bySalary implements Comparator{
	
	@Override
	public int compare(Object o1,Object o2)
	{
		Employee v1 = (Employee)o1;
		Employee v2 = (Employee)o2;
		//bySalary v2 = (bySalary)o2;
		if(v1.salary>v2.salary)
			return 1;
		else if(v1.salary<v2.salary)
			return -1;
		else
			return 0;
		
	}
}
