package Hospitalms;
import java.util.*;
public class Driver{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("---Book an appointment---");
		patinet[] p = {new patinet("21-12-2025", 21, "chaitugmail.com", "pradeep"),
						new patinet("22-12-2025", 11, "xyz@gmail.com", "prade"),
						new patinet("16-12-2025", 25, "lana@gmail.com", "Lana"),
						new patinet("19-12-2025", 29, "weeekend@gmail.com", "Week")};
		
		
		System.out.println("-- To view Doctor Appointments-- \nEnter:1");
		System.out.println("2 Enter:1");
		int ch = sc.nextInt();
		if(ch==1)
		{
			Doctor d = new Doctor(p);
			d.displayDetails();
			
		}
		
		
		
		
		
		
	}

}
