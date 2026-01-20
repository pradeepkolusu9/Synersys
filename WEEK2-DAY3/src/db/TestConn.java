package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestConn {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
 
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url = "jdbc:mysql://localhost:3306";
		Connection c = DriverManager.getConnection(url, "root", "root");
		System.out.println(c+" successfull!!");
		Statement s = c.createStatement();
		s.execute("create database reczo;");
		System.out.println("database created successfull!!!");
		c.close();
		
		
	}

}
