package diamond;

public class Boy implements Docy,Pysy{
	int x=12;
	void m2()
	{
		System.out.println("Hello there ");
	}
	public static void main(String[] args) {
		Boy b = new Boy();
		b.treatment();
		Pysy.salary();
	
		
	}
	@Override 
	public void treatment() {
		System.out.println("hello there i am ready for treat ");
		
	}
}
