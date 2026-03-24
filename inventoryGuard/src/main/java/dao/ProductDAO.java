package dao;

import util.DBUtil;
import entity.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductDAO {

    public void addProduct(Product p) {

        try {

            Connection con = DBUtil.getConnection();

            String sql = "insert into product(product_name,category,price) values(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());

            ps.executeUpdate();

            System.out.println("Product Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewProducts() {

        try {

            Connection con = DBUtil.getConnection();

            String sql = "select * from product";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(rs.getInt(1) + "  " +
                        rs.getString(2) + "  " +
                        rs.getString(3) + "  " +
                        rs.getDouble(4));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateProduct(String name, double price) {

        try {

            Connection con = DBUtil.getConnection();

            String sql = "update product set price=? where product_name=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, price);
            ps.setString(2, name);

            ps.executeUpdate();

            System.out.println("Product Updated");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteProduct(String name) {

        try {

            Connection con = DBUtil.getConnection();

            String sql = "delete from product where product_name=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);

            ps.executeUpdate();

            System.out.println("Product Deleted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}