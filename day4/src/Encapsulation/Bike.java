package Encapsulation;
abstract class Duke {
	abstract void run();

}
public class Bike extends Duke
{

	@Override
	void run() {
		System.out.println("Running");
		
	}
	public static void main(String[] args) {
		Duke d = new Bike();
		d.run();
	}
	
}
