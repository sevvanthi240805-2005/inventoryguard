package main;

import service.ProductService;
import service.StockService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductService ps = new ProductService();
        StockService ss = new StockService();

        int choice;

        do {

            System.out.println("\n===== INVENTORYGUARD SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Add Stock");
            System.out.println("4. Buy Stock");
            System.out.println("5. View Stock");
            System.out.println("6. Delete Stock");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Category: ");
                    String cat = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    ps.addProduct(name, cat, price);
                    break;

                case 2:
                    ps.viewProducts();
                    break;

                case 3:
                    System.out.print("Product Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    System.out.print("Price: ");
                    double pr = sc.nextDouble();
                    sc.nextLine();

                    ss.addStock(pname, qty, pr);
                    break;

                case 4:
                    System.out.print("Product Name: ");
                    String buyName = sc.nextLine();

                    System.out.print("Quantity to Buy: ");
                    int buyQty = sc.nextInt();

                    System.out.print("Price: ");
                    double buyPrice = sc.nextDouble();
                    sc.nextLine();

                    ss.buyStock(buyName, buyQty, buyPrice);
                    break;

                case 5:
                    ss.viewStock();
                    break;

                case 6:
                    System.out.print("Product Name to Delete: ");
                    String del = sc.nextLine();

                    ss.deleteStock(del);
                    break;

                case 7:
                    System.out.println("Program Closed Successfully");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 7);

        sc.close();
    }
}