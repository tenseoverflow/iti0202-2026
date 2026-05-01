package ee.taltech.iti0202.exam.cart;

import java.util.ArrayList;
import java.util.List;

/**
 * Cart listener that records every event as a string in an internal log.
 */
public class LoggingListener implements CartListener {

    List<String> logging = new ArrayList<>();

    @Override
    public void onItemAdded(CartItem item) {
        String theLog = "ADDED " + item.name() + " x" + item.quantity();

        logging.add(theLog);
    }

    @Override
    public void onItemRemoved(CartItem item) {
        String theLog = "REMOVED " + item.name() + " x" + item.quantity();

        logging.add(theLog);
    }

    @Override
    public void onCheckout(double finalTotal) {
        logging.add("CHECKOUT " + finalTotal);
    }

    /**
     * @return a copy of the event log in insertion order
     */
    public List<String> getLog() {
        return logging;
    }
}
