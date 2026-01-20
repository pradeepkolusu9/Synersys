package Data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DEMO1 {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/prady?";
		Connection c = DriverManager.getConnection(url, "root", "root");
		System.out.println(c+"sucessful");
		Statement st=c.createStatement();
		//st.execute("Create database prady;");
		//System.out.println("databasecreation is done ");
		//st.execute("create table clg(id int,name varchar(20),age int);");
		//st.execute("insert into clg(id,name,age) values (12,'Praddy',21),(2,'Kp',31),(3,'chandu',22),(4,'hola',2);");
		
		//st.execute("delete from clg where name='Praddy';");
		boolean f=st.execute("drop table clg");
		System.out.println(f);
		c.close();
	}
}
