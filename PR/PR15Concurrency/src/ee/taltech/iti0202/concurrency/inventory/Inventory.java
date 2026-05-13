package ee.taltech.iti0202.concurrency.inventory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {

    private final Map<String, Integer> stock = new HashMap<>();

    /**
     * Adds the given quantity to the stock of the specified item.
     *
     * @param item the item name
     * @param qty  the quantity to add
     */
    public synchronized void addStock(String item, int qty) {
        stock.put(item, getStock(item) + qty);
    }

    /**
     * Attempts to remove the given quantity from the stock of the specified item.
     * Returns {@code false} without changing state if there is not enough stock.
     *
     * @param item the item name
     * @param qty  the quantity to remove
     * @return {@code true} if the stock was successfully reduced, {@code false} otherwise
     */
    public synchronized boolean tryRemoveStock(String item, int qty) {
        int current = getStock(item);
        if (current >= qty) {
            stock.put(item, current - qty);
            return true;
        }
        return false;
    }

    /**
     * Returns the current stock count for the specified item.
     *
     * @param item the item name
     * @return current stock level, or 0 if the item is not tracked
     */
    public int getStock(String item) {
        return stock.getOrDefault(item, 0);
    }

    // Run this BEFORE you fix Inventory to see the race condition live: the
    // "Lost" line will be non-zero. After the fix, expected and actual match.
    public static void main(String[] args) throws InterruptedException {
        final int threadCount = 10;
        final int addsPerThread = 10_000;
        Inventory inventory = new Inventory();

        // Creates "threadCount" amount of threads
        // Each thread adds "addsPerThread" amount of product
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < threadCount; i++) {
            threads.add(new Thread(() -> {
                for (int j = 0; j < addsPerThread; j++) {
                    inventory.addStock("widget", 1);
                }
            }));
        }

        // Start all threads
        for (Thread t : threads) {
            t.start();
        }

        // Wait for all threads to finish their job
        for (Thread t : threads) {
            t.join();
        }

        int expected = threadCount * addsPerThread;
        int actual = inventory.getStock("widget");
        System.out.println("Expected: " + expected);
        System.out.println("Actual:   " + actual);
        System.out.println("Lost:     " + (expected - actual));
    }
}
