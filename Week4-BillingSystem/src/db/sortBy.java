package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class sortBy {

	public void sortByPrice(int min,int max) throws SQLException, ClassNotFoundException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/bill?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String query="call sortByprice(?,?);";
		PreparedStatement ps = c.prepareStatement(query);
		ps.setInt(1,min);
		ps.setInt(2,max);
		System.out.println("<---Here are dishes according to filters---->");
		ResultSet rs = ps.executeQuery();
		System.out.println("-------------------------------------");
		while(rs.next())
		{
			System.out.println("|"+rs.getObject(1)+"|"+rs.getObject(2)+"|"+rs.getObject(3)+"|"+rs.getObject(4)+"|");
		}
		System.out.println("-------------------------------------");
	}
}
