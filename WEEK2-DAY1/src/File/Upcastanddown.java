package File;

class upcast{
	int a =10;
	void display()
	{
		System.out.println("a value:"+a);
	}
	

}
public class Upcastanddown 
{
	public static void main(String[] args) {
		upcast b = new upcast();
		b.display();
		
	}
}