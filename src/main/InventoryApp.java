package main;

import dao.ProductDAO;
import model.Product;
import util.DBConnection;

import java.util.List;
import java.util.Scanner;



public class InventoryApp {

    private static ProductDAO productDAO = new ProductDAO();
    private static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        System.out.println("INVENTORY MANAGEMENT SYSTEM");

        boolean running = true;

        while (running) {
            displayMenu();

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            System.out.println();
            switch (choice) {
                case 1:
                    addNewProduct();
                    break;
                case 2:
                    viewAllProducts();
                    break;
                case 3:
                    updateQuantity();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    searchProduct();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using Inventory Management System!");
                    System.out.println("Have a great day");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter 1-6.");
            }

            System.out.println();
        }
        DBConnection.closeConnection();
        scanner.close();
    }
    private static void displayMenu() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│          MAIN MENU                      │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  1. Add New Product                     │");
        System.out.println("│  2. View All Products                   │");
        System.out.println("│  3. Update Product Quantity             │");
        System.out.println("│  4. Delete Product                      │");
        System.out.println("│  5. Search Product by ID                │");
        System.out.println("│  6. Exit                                │");
        System.out.println("└─────────────────────────────────────────┘");
    }

    private static void addNewProduct() {
        System.out.println("ADD NEW PRODUCT");
        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Price: ₹");
        double price = scanner.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Category: ");
        String category = scanner.nextLine();

        Product product = new Product(name, price, quantity, category);
        boolean success = productDAO.addProduct(product);
        if (success) {
            System.out.println("Product'" + name + "'added successfully!");
        } else {
            System.out.println("Failed to add product!");
        }
    }

    private static void viewAllProducts() {
        System.out.println(" ALL PRODUCTS IN INVENTORY");
        List<Product> products = productDAO.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("No products found in inventory!");
        } else {
            System.out.println("Total Products: " + products.size());
            System.out.println("─────────────────────────────────────────────");

            for (Product product : products) {
                System.out.println(product);
            }

            System.out.println("───────────────────────────────────────────");
        }
    }

    private static void updateQuantity() {
        System.out.println("UPDATE PRODUCT QUANTITY");
        System.out.print("Enter Product ID: ");
        int productId = scanner.nextInt();

        System.out.print("Enter New Quantity: ");
        int newQuantity = scanner.nextInt();
        scanner.nextLine();

        boolean success = productDAO.updateProductQuantity(productId, newQuantity);

        if (success) {
            System.out.println("Quantity updated to " + newQuantity + " for Product ID: " + productId);
        }
    }

    private static void deleteProduct() {

        System.out.println("DELETE PRODUCT");
        System.out.print("Enter Product ID to delete: ");
        int productId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Are you sure you want to delete this product? (yes/no): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            boolean success = productDAO.deleteProduct(productId);

            if (success) {
                System.out.println("Product deleted successfully!");
            }
        } else {
            System.out.println("Deletion cancelled!");
        }
    }

    private static void searchProduct() {
        System.out.println("SEARCH PRODUCT BY ID");
        System.out.print("Enter Product ID: ");
        int productId = scanner.nextInt();
        scanner.nextLine();
        Product product = productDAO.getProductById(productId);

        if (product != null) {
            System.out.println("Product Found:");
            System.out.println("─────────────────────────────────────────────────────");
            System.out.println(product);
            System.out.println("───────────────────────────────────────────────────────");
        } else {
            System.out.println("Product not found with ID: " + productId);
        }
    }
}
