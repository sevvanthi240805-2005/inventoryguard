package dao;

import util.DBUtil;
import entity.Stock;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StockDAO {

    // ADD NEW STOCK
    public void addStock(Stock s) {

        try {

            Connection con = DBUtil.getConnection();

            String sql = "insert into stock(product_name,quantity,total_price) values(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getProductName());
            ps.setInt(2, s.getQuantity());
            ps.setDouble(3, s.getTotalPrice());

            ps.executeUpdate();

            System.out.println("Stock Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // BUY STOCK (Increase Quantity)
    public void buyStock(String productName, int quantity, double price) {

        try {

            Connection con = DBUtil.getConnection();

            // Get existing quantity
            String select = "select quantity from stock where product_name=?";
            PreparedStatement ps1 = con.prepareStatement(select);
            ps1.setString(1, productName);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                int oldQty = rs.getInt(1);
                int newQty = oldQty + quantity;

                double total = newQty * price;

                // Update stock
                String update = "update stock set quantity=?, total_price=? where product_name=?";
                PreparedStatement ps2 = con.prepareStatement(update);

                ps2.setInt(1, newQty);
                ps2.setDouble(2, total);
                ps2.setString(3, productName);

                ps2.executeUpdate();

                System.out.println("Stock Updated Successfully");

            } else {
                System.out.println("Product not found in stock");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // VIEW STOCK + LOW STOCK ALERT
    public void viewStock() {

        try {

            Connection con = DBUtil.getConnection();

            String sql = "select * from stock";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int qty = rs.getInt(3);

                System.out.println(rs.getInt(1) + "  " +
                        rs.getString(2) + "  " +
                        qty + "  " +
                        rs.getDouble(4));

                if (qty < 5) {
                    System.out.println("⚠ LOW STOCK ALERT");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE STOCK
    public void deleteStock(String name) {

        try {

            Connection con = DBUtil.getConnection();

            String sql = "delete from stock where product_name=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);

            ps.executeUpdate();

            System.out.println("Stock Deleted Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}