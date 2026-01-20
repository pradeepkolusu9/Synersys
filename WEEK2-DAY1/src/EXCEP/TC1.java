package EXCEP;
import java.util.*;

public class TC1 {
	public static void main(String[] args) throws Customexp {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age ");
		int age = sc.nextInt();
		
			if(age<18)
			{
				throw new Customexp("Wait for some time nibbba");
			}
			else if(age>=45)
			{
				throw new Customexp("too late u oldy");
			}
			else
			{
				System.out.println("Proceed");
			}
				
		
		/*catch(Customexp e)
		{
			System.out.println(e);
			
		}*/
	}

}
