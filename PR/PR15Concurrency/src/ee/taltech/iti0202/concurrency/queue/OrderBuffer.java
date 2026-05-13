package ee.taltech.iti0202.concurrency.queue;

import ee.taltech.iti0202.concurrency.Order;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class OrderBuffer {

    private final Queue<BufferItem> queue = new LinkedList<>();
    private final int capacity;

    /**
     * Creates an OrderBuffer with the given maximum capacity.
     *
     * @param capacity the maximum number of items the buffer can hold
     */
    public OrderBuffer(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Adds an item to the buffer.
     * Blocks if the buffer is at capacity until a consumer makes space.
     *
     * @param item the item to add
     * @throws InterruptedException if the calling thread is interrupted while waiting
     */
    public synchronized void submit(BufferItem item) throws InterruptedException {
        while (queue.size() >= capacity) {
            wait();
        }
        queue.add(item);
        notifyAll();
    }

    /**
     * Removes and returns the next item from the buffer.
     * Blocks if the buffer is empty until a producer adds an item.
     *
     * @return the next item in the queue
     * @throws InterruptedException if the calling thread is interrupted while waiting
     */
    public synchronized BufferItem take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        BufferItem message = queue.remove();
        notifyAll();
        return message;
    }

    // Run this once OrderBuffer, OrderSubmitter, and OrderHandler are all implemented.
    // The handler should print every order in submission order, then stop after
    // pulling the Stop poison pill.
    public static void main(String[] args) throws InterruptedException {
        final int bufferCapacity = 3;
        OrderBuffer buffer = new OrderBuffer(bufferCapacity);
        List<Order> orders = List.of(new Order("ORD-1", "apple", 5), new Order("ORD-2", "banana", 2),
                new Order("ORD-3", "cherry", 8), new Order("ORD-4", "date", 1), new Order("ORD-5", "elderberry", 4));

        OrderSubmitter submitter = new OrderSubmitter(buffer, orders);
        OrderHandler handler = new OrderHandler(buffer);

        Thread producer = new Thread(submitter, "producer");
        Thread consumer = new Thread(handler, "consumer");
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        System.out.println("Handled " + handler.getHandledOrders().size() + " orders:");
        handler.getHandledOrders().forEach(o -> System.out.println("  " + o));
    }
}
