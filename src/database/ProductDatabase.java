package database;

import entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductDatabase {
    private static ProductDatabase instance; // Singleton instance
    private final List<Product> products; // List to store products

    // Private constructor to enforce singleton pattern
    private ProductDatabase() {
        products = new ArrayList<>();
    }

    // Singleton pattern
    public static ProductDatabase getInstance() {
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }

    // Method to add a product
    public boolean addProduct(Product product) {
        if (findProductById(product.getId()).isPresent()) {
            return false;
        }
        products.add(product);
        return true;
    }

    // Method to update a product by ID
    public boolean updateProduct(String id, Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equalsIgnoreCase(id)) {
                products.set(i, updatedProduct);
                return true;
            }
        }
        return false;
    }

    // Method to get all products
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    // Method to delete a product by ID
    public boolean deleteProduct(String id) {
        Optional<Product> productOpt = findProductById(id);
        if (productOpt.isEmpty()) {
            return false;
        }
        products.remove(productOpt.get());
        return true;
    }

    // Method to find a product by ID
    public Optional<Product> findProductById(String id) {
        return products.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst();
    }
}