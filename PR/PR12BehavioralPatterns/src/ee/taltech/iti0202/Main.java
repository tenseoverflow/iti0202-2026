package ee.taltech.iti0202;

import ee.taltech.iti0202.cart.Item;
import ee.taltech.iti0202.cart.ShoppingCart;
import ee.taltech.iti0202.order.Order;
import ee.taltech.iti0202.order.OrderStatus;
import ee.taltech.iti0202.order.observer.EmailNotifier;
import ee.taltech.iti0202.order.observer.InventorySystem;
import ee.taltech.iti0202.order.observer.SMSNotifier;
import ee.taltech.iti0202.payment.PaymentResult;
import ee.taltech.iti0202.payment.strategy.CreditCardPayment;
import ee.taltech.iti0202.payment.strategy.PayPalPayment;

public class Main {

    private static final double LOL = 999.99;
    private static final double SHOW = 29.99;

    public static void main(String[] args) {
        // === 1. Strategy pattern: Payment processing ===
        System.out.println("=== Strategy: Payment Processing ===");

        ShoppingCart cart = new ShoppingCart();
        cart.addItem(new Item("Laptop", LOL, 1));
        cart.addItem(new Item("Mouse", SHOW, 2));

        System.out.println(cart);
        // Shopping Cart:
        // ====================
        // Laptop (999.99€ x 1 = 999.99€)
        // Mouse (29.99€ x 2 = 59.98€)
        // ====================
        // Total: 1059.97€ (3 items)

        // Try with credit card
        cart.setPaymentStrategy(new CreditCardPayment("4532015112830366", "123", "12/30", "John Doe"));
        PaymentResult result = cart.checkout();
        System.out.println("Credit card: " + result);
        // Credit card: Payment of 1059.97€ processed successfully using card **** **** **** 0366

        // Switch strategy at runtime to PayPal
        cart.setPaymentStrategy(new PayPalPayment("john.doe@example.com", "password123"));
        result = cart.checkout();
        System.out.println("PayPal: " + result);
        // PayPal: PayPal payment of 1059.97€ processed successfully for j***@example.com

        System.out.println();

        // === 2. Cart to Order: Bridging Strategy and Observer ===
        System.out.println("=== PlaceOrder: Strategy -> Observer ===");

        cart.setPaymentStrategy(new CreditCardPayment("4532015112830366", "123", "12/30", "John Doe"));
        Order order = cart.placeOrder();

        System.out.println("Order created: #" + order.getOrderId());
        System.out.println("Cart after placeOrder: " + cart.getItemCount() + " items");
        // Cart after placeOrder: 0 items

        System.out.println();

        // === 3. Observer pattern: Order tracking ===
        System.out.println("=== Observer: Order Tracking ===");

        // Register observers
        order.addObserver(new EmailNotifier("john.doe@example.com"));
        order.addObserver(new SMSNotifier("+372 5123 4567"));

        InventorySystem inventory = new InventorySystem();
        order.addObserver(inventory);

        System.out.println("Observers registered: " + order.getObserverCount());
        // Observers registered: 3

        System.out.println();

        // Status transitions trigger all observers
        System.out.println("--- Confirming order ---");
        order.setStatus(OrderStatus.CONFIRMED);
        // [EMAIL] To: john.doe@example.com ...
        // [SMS] To: +372 5123 4567 ...
        // [INVENTORY] Updating for order ...

        System.out.println("--- Shipping order ---");
        order.setStatus(OrderStatus.SHIPPED);
        // All observers notified again

        System.out.println("--- Delivering order ---");
        order.setStatus(OrderStatus.DELIVERED);
        // All observers notified again

        System.out.println("Laptop stock after order: " + inventory.getStock("Laptop"));
        System.out.println("Mouse stock after order: " + inventory.getStock("Mouse"));
    }
}
