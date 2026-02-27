package ee.taltech.iti0202.stock.service;

import ee.taltech.iti0202.stock.exceptions.ProductRegistrationException;
import ee.taltech.iti0202.stock.product.Product;
import ee.taltech.iti0202.stock.stock.Stock;

/**
 * A class that provides services for using Stock.
 * <p>
 * StockService is responsible for handling higher-level operations
 * related to Stock and Product registration.
 * It allows registering new products and storing them in a specific stock.
 * <p>
 * The service works with a given Stock instance and performs operations
 * such as validating input, creating products, and managing stock interactions.
 */
public class StockService {
    private final Stock stock;

    public StockService(Stock stock) {
        this.stock = stock;
    }

    /**
     * Register a product in the system.
     * This method should attempt to create and add a new product to the stock.
     * If adding to stock fails due to a stock-related issue, then throw a
     * ProductRegistrationException and include the original cause.
     *
     * @param name  product name
     * @param price product price
     * @return true if product successfully registered
     * @throws ProductRegistrationException if failed
     */
    public boolean registerProduct(String name, int price) throws ProductRegistrationException {
        try {
            Product newProduct = new Product(name, price);

            this.stock.addProduct(newProduct);

            return true;
        } catch (Exception e) {
            throw new ProductRegistrationException("Register failed: " + e.getMessage(), e);
        }
    }
}
