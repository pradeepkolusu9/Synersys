package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class delDish {

	public void dt(int t_n,int d_id) throws SQLException, ClassNotFoundException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/bill?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String query="call delDish(?,?);";
		PreparedStatement ps = c.prepareStatement(query);
		ps.setInt(1,t_n);
		ps.setInt(2,d_id);
		System.out.println("<---Removed Item successfully---->");
		int row=ps.executeUpdate();
		System.out.println(row);
	}
}
