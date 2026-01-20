package testing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
public class DemoTest {
	@Test
	public static void main(String[] args) throws Exception	
	{
	
		demo d = new demo();
		String res =d.display();
		assertEquals("Data can be fetched","");
		
	}
}
