package ee.taltech.iti0202.exam.cart;

import java.util.ArrayList;
import java.util.List;

/**
 * Cart listener that records every event as a string in an internal log.
 */
public class LoggingListener implements CartListener {

    @Override
    public void onItemAdded(CartItem item) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void onItemRemoved(CartItem item) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void onCheckout(double finalTotal) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return a copy of the event log in insertion order
     */
    public List<String> getLog() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
