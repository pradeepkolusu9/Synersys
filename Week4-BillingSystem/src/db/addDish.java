package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class addDish {
	public void ad(int t_n,int d_id,int q_no) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/bill?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String query="call addDish(?,?,?);";
		PreparedStatement ps = c.prepareStatement(query);
		ps.setInt(1,t_n);
		ps.setInt(2,d_id);
		ps.setInt(3,q_no);
		System.out.println("<----Added successfully---->");
		/*int row =ps.executeUpdate();
		System.out.println(row);*/
	}

}
