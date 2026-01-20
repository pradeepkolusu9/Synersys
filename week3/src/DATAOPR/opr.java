package DATAOPR;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class opr {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/world?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		ResultSet rs=st.executeQuery("select * from city where CountryCode='AFG';");
		System.out.println(rs);
		while(rs.next())
		{
			/*System.out.println(rs.getObject(1));
			System.out.println(rs.getObject(2));*/
			System.out.println(rs.getObject(3));
			//System.out.println(rs.getObject(4));
		}

	}

}
