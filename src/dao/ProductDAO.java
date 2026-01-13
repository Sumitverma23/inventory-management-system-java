package dao;
import model.Product;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ProductDAO {
    private Connection connection;


    public ProductDAO() {
        this.connection = DBConnection.getConnection();
    }


    public boolean addProduct(Product product) {
        String sql = "INSERT INTO products (product_name, price, quantity, category) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, product.getProductName());
            pstmt.setDouble(2, product.getPrice());
            pstmt.setInt(3, product.getQuantity());
            pstmt.setString(4, product.getCategory());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Product added successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error adding product!");
            e.printStackTrace();
        }

        return false;
    }


    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");
                String category = rs.getString("category");

                Product product = new Product(id, name, price, quantity, category);
                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching products!");
            e.printStackTrace();
        }

        return products;
    }


    public boolean updateProductQuantity(int productId, int newQuantity) {
        String sql = "UPDATE products SET quantity = ? WHERE product_id = ?";

        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, newQuantity);
            pstmt.setInt(2, productId);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Quantity updated successfully!");
                return true;
            } else {
                System.out.println("Product ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating quantity!");
            e.printStackTrace();
        }

        return false;
    }


    public boolean deleteProduct(int productId) {
        String sql = "DELETE FROM products WHERE product_id = ?";

        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, productId);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Product deleted successfully!");
                return true;
            } else {
                System.out.println("Product ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting product!");
            e.printStackTrace();
        }

        return false;
    }


    public Product getProductById(int productId) {
        String sql = "SELECT * FROM products WHERE product_id = ?";

        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, productId);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");
                String category = rs.getString("category");

                return new Product(id, name, price, quantity, category);
            } else {
                System.out.println("Product not found with ID: " + productId);
            }

        } catch (SQLException e) {
            System.out.println("Error searching product!");
            e.printStackTrace();
        }

        return null;
    }

}
