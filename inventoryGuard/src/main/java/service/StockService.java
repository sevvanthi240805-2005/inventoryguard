package service;

import dao.StockDAO;
import entity.Stock;

public class StockService {

    StockDAO dao = new StockDAO();

    // ADD STOCK
    public void addStock(String name, int qty, double price) {

        double total = qty * price;

        Stock s = new Stock(name, qty, total);

        dao.addStock(s);
    }

    // BUY STOCK (Increase Quantity)
    public void buyStock(String name, int qty, double price) {

        dao.buyStock(name, qty, price);
    }

    // VIEW STOCK
    public void viewStock() {
        dao.viewStock();
    }

    // DELETE STOCK
    public void deleteStock(String name) {
        dao.deleteStock(name);
    }
}