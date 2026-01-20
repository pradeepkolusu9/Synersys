package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class connectivity {
	public PreparedStatement cont() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306:bill?";
		Connection c = DriverManager.getConnection(url,"root","root");
		return null;	
	}
}
