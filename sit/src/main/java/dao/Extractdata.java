package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Extractdata {
	public List<String> getData() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");	
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String query="select uname from used;";
		ResultSet rs = st.executeQuery(query);
		List<String> users = new ArrayList<String>();
		while(rs.next())
		{
			users.add(rs.getString(1));
		}
		return users;
		
	}

}
