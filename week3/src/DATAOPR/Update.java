package DATAOPR;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Update {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/prady?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		//st.execute("insert into clg(id,name,gae) values(1,'praddy',123);");
		//st.execute("alter table clg add column salary int not null;");
		//st.execute("update clg set gae=gae+12;");
		//st.execute("alter table clg rename column gae to age;");
		//st.execute("alter table clg add column performance varchar(20);");
		//st.execute("alter table clg drop column performance ;");
		st.execute("rename table clg to studentsdb;");
	}

}
