package Preparedest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ps1 {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/prady?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		//String q="insert into food(item) values(?)";-->> INSERTION
		//String  q="update food set foodtype=? where item=?";
		//String  q="alter table food  drop column foodtype";-----> for a specific coloum to be gone 
		PreparedStatement ps = c.prepareStatement("");
		/*
		 *
		 * ps.setString(1,"pulav");
			ps.setInt(2,2000);
			it is used to update 
		//ps.setInt(1,2000);
		//ps.setInt(2,50);--------------->used for insertion;
		/*ps.setInt(2,420);
		ps.setString(3,"biryani");
		ps.setInt(4,21);*/
		//ps.setInt(1,21);
		//ps.setInt(1, 42);
		
		int rows=ps.executeUpdate();
		System.out.println(rows+"done!!!");
		ps.close();
		c.close();
	}
}
