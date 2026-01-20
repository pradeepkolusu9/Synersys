package comparable;

import java.util.*;

public class Driver {

	public static void main(String[] args) {
		Student s1 = new Student("abc",97,69);
		Student s2 = new Student("xyx",90,60);
		Student s3 = new Student("lana",99,61);
		Student  arr[] = {s1,s2,s3};
		
		
		Arrays.sort(arr);
		for(Student ss:arr)
		{
			System.out.println(ss);
		}
		
	}
}
