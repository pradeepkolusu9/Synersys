package db;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class GenerateBill {

    public void generateBill(int tableNo) throws Exception {

        // 1. Get subtotal from calculation class
        calTo calc = new calTo();
        BigDecimal subtotal = calc.calculateSubtotal(tableNo);

        // 2. GST & total (presentation-side calculation)
        BigDecimal gst = subtotal.multiply(new BigDecimal("0.05"))
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(gst);

        // 3. DB connection for item listing
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bill", "root", "root");

        // 4. Write bill to file
        BillFileWriter.writeBill(
                con, tableNo, subtotal, gst, total
        );

        
        //System.out.println("Bill file generated successfully.");
        PreparedStatement ps = con.prepareStatement("call ordercomplete(?);");
        ps.setInt(1, tableNo);
        int raw = ps.executeUpdate();
        System.out.println("Bill file generated successfully."+raw);
    }
}
