package File;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
public class Filee {
	public static void main(String[] args) {
		try
		{
		FileOutputStream f = new FileOutputStream("C:/Users/Pradeep/Desktop/Prady/demo.txt");
				System.out.println("File is crated ");
		}
		catch(FileNotFoundException e)
		{
			System.out.println("File not found ");
		}
		finally
		{
			System.out.println("created");
		}
			
	}
}
