package Prob;

import java.util.Objects;

public class Employee {
	/*private int id_num;
	private String emp_name;
	private double salary;*/
	int id_num;
	String emp_name;
	double salary;
	/*public Employee()
	{
		super();
		
	}
	public Employee(int id_num)
	{
		super();
		this.id_num=id_num;
		
	}
	public Employee(String emp_name)
	{
		super();
		this.emp_name=emp_name;
		
	}
	public Employee(double salary)
	{
		super();
		this.salary= salary;
	
	}*/
	public Employee(int id_num, String emp_name, double salary) {
		super();
		this.id_num = id_num;
		this.emp_name = emp_name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id_num=" + id_num + ", emp_name=" + emp_name + ", salary=" + salary + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(emp_name, id_num, salary);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(emp_name, other.emp_name) && id_num == other.id_num
				&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
	}
	

}
