import database.ProductDatabase;
import java.util.Scanner;

import entity.DigitalProduct;
import entity.PhysicalProduct;
import entity.Product;
import factory.ProductFactory;

import java.util.List;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ProductDatabase database = ProductDatabase.getInstance();

    public static void main(String[] args) {
        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            int choice = readInt("Your choice: ");

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    displayProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    isRunning = false;
                    System.out.println("Program exited.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1 to 5.");
            }
        }
    }

    // Displays the main menu options to the user.
    private static void printMenu() {
        System.out.println("\n---------------------- PRODUCT MANAGEMENT ----------------------");
        System.out.println("1. Add new product");
        System.out.println("2. View product list");
        System.out.println("3. Update product information");
        System.out.println("4. Delete product");
        System.out.println("5. Exit");
        System.out.println("---------------------------------------------------------------");
    }

    // Adds a new product to the database.
    private static void addProduct() {
        Product product = inputProductInfo(false, null);

        if (product == null) {
            System.out.println("Failed to create product.");
        } else {
            if (database.addProduct(product)) {
                System.out.println("Product added successfully.");
            } else {
                System.out.println("ID already exists. Cannot add product.");
            }
        }
    }

    // Displays the list of products in the database.
    private static void displayProducts() {
        List<Product> productList = database.getProducts();
        if (productList.isEmpty()) {
            System.out.println("Product list is empty.");
        } else {
            System.out.println("\n====================== PRODUCT LIST =================================");
            System.out.printf("%-10s %-20s %-10s %-15s %-15s%n",
                    "ID", "Name", "Price", "Type", "Extra");

            System.out.println("----------------------------------------------------------");

            for (Product product : productList) {
                if (product instanceof PhysicalProduct) {
                    PhysicalProduct p = (PhysicalProduct) product;
                    System.out.printf("%-10s %-20s %-10.2f %-15s %-15.2f kg%n",
                            p.getId(), p.getName(), p.getPrice(), "Physical", p.getWeight());
                } else if (product instanceof DigitalProduct) {
                    DigitalProduct d = (DigitalProduct) product;
                    System.out.printf("%-10s %-20s %-10.2f %-15s %-15.2f MB%n",
                            d.getId(), d.getName(), d.getPrice(), "Digital", d.getSize());
                }
            }

            System.out.println("=======================================================================2");
        }
    }

    // Updates the information of an existing product in the database.
    private static void updateProduct() {
        String productId = readNonEmptyString("Enter product ID to update: ");
        Product existingProduct = database.findProductById(productId).orElse(null);

        if (existingProduct == null) {
            System.out.println("Product not found with ID: " + productId);
        } else {
            Product updatedProduct = inputProductInfo(true, existingProduct.getId());

            if (updatedProduct == null) {
                System.out.println("Update failed.");
            } else {
                if (database.updateProduct(productId, updatedProduct)) {
                    System.out.println("Product updated successfully.");
                } else {
                    System.out.println("Update failed.");
                }
            }
        }
    }

    // Deletes a product from the database.
    private static void deleteProduct() {
        String productId = readNonEmptyString("Enter product ID to delete: ");

        if (database.deleteProduct(productId)) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found with ID: " + productId);
        }
    }

    // Prompts the user to enter product information.
    private static Product inputProductInfo(boolean isUpdate, String existingId) {
        int productType = readProductType();

        String id = isUpdate ? existingId : readNonEmptyString("Enter product ID: ");
        String name = readNonEmptyString("Enter product name: ");
        double price = readNonNegativeDouble("Enter product price: ");

        double extraValue;
        if (productType == 1) {
            extraValue = readNonNegativeDouble("Enter weight (kg): ");
        } else {
            extraValue = readNonNegativeDouble("Enter size (MB): ");
        }

        return ProductFactory.createProduct(productType, id, name, price, extraValue);
    }

    // Reads the type of product from the user.
    private static int readProductType() {
        while (true) {
            System.out.println("Select product type:");
            System.out.println("1. Physical Product");
            System.out.println("2. Digital Product");

            int choice = readInt("Enter choice: ");

            if (choice == 1 || choice == 2) {
                return choice;
            }

            System.out.println("Invalid product type.");
        }
    }

    // Helper methods to read user input.
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readNonNegativeDouble(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                double value = Double.parseDouble(input);
                if (value >= 0) {
                    return value;
                }
                System.out.println("Value must be >= 0.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty.");
        }
    }
}