package Data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class jDbC {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306";
		Connection c = DriverManager.getConnection(url, "root", "root");
		System.out.println(c+"sucessful");
		Statement st=c.createStatement();
		st.execute("Create database prady;");
		System.out.println("databasecreation is done ");
		c.close();
	}

}
