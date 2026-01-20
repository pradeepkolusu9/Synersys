package testingsit.sit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.SQLException;

import org.junit.jupiter.api.Test;

import dao.Extractdata;
public class ExtractDataTest {
	@Test
	public void checkUser() throws ClassNotFoundException, SQLException
	{
		Extractdata e = new Extractdata();
		int len =e.getData().size();
		assertEquals(4,len);
	}
}
