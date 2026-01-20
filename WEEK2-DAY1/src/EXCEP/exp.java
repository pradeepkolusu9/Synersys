package EXCEP;
import java.util.*;import javax.crypto.AEADBadTagException;
public class exp {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5};
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		try
		{
			System.out.println(arr[a]);
			System.out.println(arr[a]/0);
		}
		catch(ArithmeticException i)//instead of this we can do what is that catch(Exception e)-so done with parent any error can be handeled here
		{
			System.out.println("We cant divide with zero");
		}
		catch(ArrayIndexOutOfBoundsException d)
		{
			System.out.println("Index out of bounds");
			
		}
		finally
		{
			System.out.println("code executed sucessfully ");
		}
		
		
	}

}
