package db;

import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BillFileWriter {

    public static void writeBill(
            Connection con,
            int tableNo,
            BigDecimal subtotal,
            BigDecimal gst,
            BigDecimal total
    ) throws SQLException, IOException {

        String fileName = "bill_table_" + tableNo + ".txt";

        try (FileWriter fw = new FileWriter(fileName);
             CallableStatement cs =
                     con.prepareCall("{ call dishesShowcase(?) }")) {

            cs.setInt(1, tableNo);
            ResultSet rs = cs.executeQuery();

            fw.write("==============================\n");
            fw.write("        HOTEL BILL\n");
            fw.write("==============================\n");
            fw.write("Table No   : " + tableNo + "\n");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            fw.write("Date & Time: " +LocalDateTime.now().format(formatter) + "\n");
            fw.write("------------------------------\n");
            fw.write(String.format("%-15s %3s %8s\n",
                    "Item", "Qty", "Price"));
            fw.write("------------------------------\n");

            while (rs.next()) {
                fw.write(String.format(
                        "%-15s %3d %8.2f\n",
                        rs.getString(1),
                        rs.getInt(2),
                        rs.getBigDecimal(3)
                ));
            }

            fw.write("------------------------------\n");
            fw.write(String.format("%-20s %8.2f\n", "Subtotal", subtotal));
            fw.write(String.format("%-20s %8.2f\n", "GST (5%)", gst));
            fw.write("------------------------------\n");
            fw.write(String.format("%-20s %8.2f\n", "TOTAL", total));
            fw.write("==============================\n");
            fw.write("Thank You! Visit Again\n");
        }
    }
}
