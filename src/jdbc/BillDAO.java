package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

import service.Bill;
import jdbc.DBConnection;

public class BillDAO {

    public void saveBill(Bill bill) {

        String sql =
          "INSERT INTO bill(bill_date, bill_time, dishes, total) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {        
            ps.setDate(1, java.sql.Date.valueOf(bill.getDate()));
            ps.setTime(2, java.sql.Time.valueOf(bill.getTime()));
            ps.setString(3, getDishNames(bill));
            ps.setDouble(4, bill.calculateTotal());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Failed to save bill.");
            e.printStackTrace();
        }
    }

    private String getDishNames(Bill bill) {
        return bill.getDishes()
                   .stream()
                   .map(d -> d.getName())
                   .reduce((a, b) -> a + ", " + b)
                   .orElse("");
    }
}
