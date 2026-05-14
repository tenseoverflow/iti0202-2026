package ee.taltech.iti0202.concurrency.dispatcher;

import ee.taltech.iti0202.concurrency.Order;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class OrderDispatchService {

    private static final int THREAD_POOL_SIZE = 5;
    private static final int MAX_RETRIES = 3;
    private static final int SHUTDOWN_TIMEOUT_SECONDS = 5;

    private final ExecutorService executorService;
    private final OrderProcessor processor;

    /**
     * Creates an OrderDispatchService with a fixed thread pool of size THREAD_POOL_SIZE.
     *
     * @param processor the processor used to fulfil each order
     */
    public OrderDispatchService(OrderProcessor processor) {
        this.processor = processor;
        this.executorService = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
    }

    /**
     * Submits each order as an OrderTask to the thread pool.
     * Returns a map from order ID to the Future holding the processing result.
     *
     * @param orders the orders to dispatch
     * @return a map of order ID to Future&lt;Boolean&gt;
     */
    public Map<String, Future<Boolean>> submitOrders(List<Order> orders) {
        var tempy = new HashMap<String, Future<Boolean>>();

        for (Order order : orders) {
            tempy.put(order.orderId(), executorService.submit(new OrderTask(order, processor, MAX_RETRIES)));
        }

        return tempy;
    }

    /**
     * Shuts down the executor service and waits for in-flight tasks to finish.
     * {@link ExecutorService#shutdown()} alone is non-blocking — pairing it with
     * {@link ExecutorService#awaitTermination} prevents the JVM from exiting
     * (or hanging) while worker threads are still draining.
     */
    public void shutdown() {
        executorService.shutdown();
        try {
            executorService.awaitTermination(SHUTDOWN_TIMEOUT_SECONDS, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            return;
        }
    }

    // Run this once OrderTask and OrderDispatchService are implemented. Each order
    // sleeps 200ms; with a pool of 5 threads, 20 orders should finish in roughly
    // 800ms instead of the sequential 4000ms.
    // Once everything works, play around with different THREAD_POOL_SIZE values.
    public static void main(String[] args) throws InterruptedException {
        final int orderCount = 20;
        final int processingMillis = 200;

        OrderProcessor slow = order -> {
            try {
                Thread.sleep(processingMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return true;
        };

        OrderDispatchService service = new OrderDispatchService(slow);

        List<Order> orders = new ArrayList<>();
        for (int i = 1; i <= orderCount; i++) {
            orders.add(new Order("ORD-" + i, "item", 1));
        }

        long start = System.currentTimeMillis();
        Map<String, Future<Boolean>> futures = service.submitOrders(orders);
        for (Future<Boolean> future : futures.values()) {
            try {
                future.get();
            } catch (ExecutionException ignored) {
            }
        }
        long elapsed = System.currentTimeMillis() - start;
        service.shutdown();

        System.out.println(
                "Processed " + orderCount + " orders of " + processingMillis + "ms each in " + elapsed + "ms");
        System.out.println("Sequential would have taken " + (orderCount * processingMillis) + "ms");
    }
}
