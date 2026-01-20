package comparable;

import java.util.Objects;

public class Student implements Comparable<Object> {

	String name;
	int marks;
	int rollno;
	public Student(String name,int marks,int rollno)
	{
		super();
		this.marks=marks;
		this.name=name;
		this.rollno=rollno;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", marks=" + marks + ", rollno=" + rollno + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(marks, name, rollno);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return marks == other.marks && Objects.equals(name, other.name) && rollno == other.rollno;
	}
	@Override
	public int compareTo(Object o)
	{
		Student s1= (Student)o;
		if(this.rollno>s1.rollno)
		{
			return 1;
		}
		else if(this.rollno<s1.rollno)
		{
			return -1;
		}
		else
		{
			return 0;
		}
	}
}
