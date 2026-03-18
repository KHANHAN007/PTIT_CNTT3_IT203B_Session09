package factory;

import entity.DigitalProduct;
import entity.PhysicalProduct;
import entity.Product;

public class ProductFactory {
    public static final int PHYSICAL = 1;
    public static final int DIGITAL = 2;

    public static Product createProduct(int type, String id, String name, double price, double extraValue) {
        switch (type) {
            case PHYSICAL:
                return new PhysicalProduct(id, name, price, extraValue);
            case DIGITAL:
                return new DigitalProduct(id, name, price, extraValue);
            default:
                throw new IllegalArgumentException("Invalid product type: " + type);
        }
    }
}