package sms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//import java.sql.Statement;

public class dbconnectivity{

	public static void  conect(student s) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/clg?";
		Connection c=DriverManager.getConnection(url,"root","root");
		String query="insert into student(roll,sname,marks,age) values(?,?,?,?);";
		PreparedStatement ps=c.prepareStatement(query);
		ps.setInt(1, s.getRoll());
		ps.setString(2, s.getSname());
		ps.setInt(3, s.getMarks());
		ps.setInt(4, s.getAge());
		ps.execute();
			
	}
	public static void  update(student s) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/clg?";
		Connection c=DriverManager.getConnection(url,"root","root");
		String query="update student set sname=?,marks=?,age=? where roll=?;";
		PreparedStatement ps=c.prepareStatement(query);
		
		ps.setString(1, s.getSname());
		ps.setInt(2, s.getMarks());
		ps.setInt(3, s.getAge());
		ps.setInt(4, s.getRoll());
		int row = ps.executeUpdate();
		System.out.println(row);
		ps.execute();
	}	
	public static void  delete(student s) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/clg?";
		Connection c=DriverManager.getConnection(url,"root","root");
		String query="delete from  student  where roll=?;";
		PreparedStatement ps=c.prepareStatement(query);
		
		ps.setInt(1, s.getRoll());
		int row = ps.executeUpdate();
		System.out.println(row);
		ps.execute();
	}	
	public static void  view(student s) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/clg?";
		Connection c=DriverManager.getConnection(url,"root","root");
		String query="select * from student;";
		PreparedStatement ps=c.prepareStatement(query);
		ResultSet rs = ps.executeQuery();

		while (rs.next()) {
		    System.out.println(
		        rs.getInt("roll") + "  " +
		        rs.getString("sname") + "  " +
		        rs.getInt("marks") + "  " +
		        rs.getInt("age")
		    );
		}
	}	
}
