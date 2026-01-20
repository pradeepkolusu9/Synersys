package db;

import java.math.BigDecimal;
import java.sql.*;

public class calTo {

    public void calculateTotal(int no) 
            throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/bill";
        Connection c = DriverManager.getConnection(url, "root", "root");
        CallableStatement cs = c.prepareCall("{ call totalcal(?, ?) }");
        cs.setInt(1, no);                         
        cs.registerOutParameter(2, Types.DECIMAL); 
        cs.execute();
        BigDecimal total = cs.getBigDecimal(2);
        System.out.println("Total Bill = " + total);
        CallableStatement cs1 = c.prepareCall("{ call dishesShowcase(?) }");
        cs1.setInt(1, no);

        ResultSet rs1 = cs1.executeQuery();
        while (rs1.next()) {
            System.out.println("|" + rs1.getObject(1) +
                               "|" + rs1.getObject(2) + "|");
        }

        rs1.close();
        cs1.close();
        cs.close();
        c.close();
    }
    public BigDecimal calculateSubtotal(int tableNo) throws SQLException {

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bill", "root", "root");

        CallableStatement cs =
                con.prepareCall("{ call totalcal(?, ?) }");

        cs.setInt(1, tableNo);
        cs.registerOutParameter(2, Types.DECIMAL);
        cs.execute();

        BigDecimal subtotal = cs.getBigDecimal(2);

        cs.close();
        con.close();

        return subtotal;
    }

}
