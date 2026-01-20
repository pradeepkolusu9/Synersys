package Preparedest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class ps2 {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/prady?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st= c.createStatement();
		String q="insert into food(no) value(?)";
		PreparedStatement ps= c.prepareStatement(q);
		ps.setInt(1,20);
		ps.execute();
		int row=ps.executeUpdate();
		System.out.println("row:"+row);
		ps.close();
		c.close();
		
		
		
	}

}
