package sms;
import java.sql.SQLException;
import java.util.*;
public class DriverTest
{
	///student s;

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Scanner sc = new Scanner(System.in);
		System.out.println("------welcome------");
		System.out.println("1.To insert the values of the stundets");
		System.out.println("2.update the values of the students");
		System.out.println("3.To delete any students details");
		System.out.println("4.view student details");
		System.out.println("--------------------");
		System.out.println("Enter the value choice ");
		int ch= sc.nextInt();
		switch(ch)
		{
			case 1:
				System.out.println("Enter the roll of student");
				int a =sc.nextInt();
				System.out.println("Enter the name of the student");
				String b=sc.next();
				sc.nextLine();
				System.out.println("Enter the marks of the student");
				int c=sc.nextInt();
				System.out.println("Enter the age of the student");
				int d=sc.nextInt();
				
				student s  = new student(a,b,c,d);
				//s.student(a,b,c,d);
				dbconnectivity.conect(s);
				break;
			case 2:
				System.out.println("Enter the roll of student");
				int a1 =sc.nextInt();
				System.out.println("Enter the name of the student");
				String b2=sc.next();
				sc.nextLine();
				System.out.println("Enter the marks of the student");
				int c1=sc.nextInt();
				System.out.println("Enter the age of the student");
				int d1=sc.nextInt();
				
				student s1 = new student(a1,b2,c1,d1);
				//s.student(a,b,c,d);
				dbconnectivity.update(s1);
				break;
			case 3:
				System.out.println("enter the roll no");
				int r1=sc.nextInt();
				student s2 = new student(r1);
				dbconnectivity.delete(s2);
				break;
			case 4:
				System.out.println("Here is the students table");
				student s3= new student();
				dbconnectivity.view(s3);
				break;
		}
		
		
		
		
		

	}

}
