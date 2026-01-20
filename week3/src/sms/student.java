package sms;

import java.util.Objects;

public class student {
	private int roll;
	private String sname;
	private int marks;
	private int age;

	public student(int roll, String sname, int marks, int age) {
		///super();
		this.roll = roll;
		this.sname = sname;
		this.marks = marks;
		this.age = age;
	}
	public student(int roll)
	{
		this.roll=roll;
	}
	public student()
	{
		
	}
	@Override
	public int hashCode() {
		return Objects.hash(age, marks, roll, sname);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		student other = (student) obj;
		return age == other.age && marks == other.marks && roll == other.roll && Objects.equals(sname, other.sname);
	}
	
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "student [roll=" + roll + ", sname=" + sname + ", marks=" + marks + ", age=" + age + "]";
	}	
}
