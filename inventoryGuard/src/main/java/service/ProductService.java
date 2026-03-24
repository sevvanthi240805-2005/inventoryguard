package service;

import dao.ProductDAO;
import entity.Product;

public class ProductService {

    ProductDAO dao = new ProductDAO();

    // ADD PRODUCT
    public void addProduct(String name, String category, double price) {

        Product p = new Product(name, category, price);
        dao.addProduct(p);
    }

    // VIEW PRODUCTS
    public void viewProducts() {
        dao.viewProducts();
    }

    // UPDATE PRODUCT
    public void updateProduct(String name, double newPrice) {
        dao.updateProduct(name, newPrice);
    }

    // DELETE PRODUCT
    public void deleteProduct(String name) {
        dao.deleteProduct(name);
    }
}