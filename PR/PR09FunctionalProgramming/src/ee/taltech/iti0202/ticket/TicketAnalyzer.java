package ee.taltech.iti0202.ticket;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Analyser for support tickets using Java's built-in functional interfaces.
 * <p>
 * This class demonstrates the use of standard functional interfaces from java.util.function:
 * - Predicate<T>: boolean-valued function for filtering
 * - Function<T,R>: transformation from type T to type R
 * - Consumer<T>: operation that accepts input and returns nothing (side effects)
 * - Supplier<T>: operation that returns a value without taking input
 */
public class TicketAnalyzer {

    /**
     * Filter tickets using a Predicate condition.
     * <p>
     * Demonstrates Predicate<Ticket> - Java's standard interface for boolean-valued functions.
     * This is equivalent to the custom TicketFilter from Task 1.
     * <p>
     * Example usage:
     * <pre>
     *     List<Ticket> urgent = filterBy(tickets, t -> t.getPriority() >= 4);
     *     List<Ticket> open = filterBy(tickets, t -> t.getStatus() == TicketStatus.OPEN);
     * </pre>
     *
     * @param tickets   list of tickets to filter
     * @param condition predicate to test each ticket against
     * @return new list containing only tickets that match the condition
     */
    public List<Ticket> filterBy(List<Ticket> tickets, Predicate<Ticket> condition) {
        List<Ticket> newTickets = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (condition.test(ticket)) {
                newTickets.add(ticket);
            }
        }
        return newTickets;
    }

    /**
     * Transform tickets into formatted report strings.
     * <p>
     * Demonstrates Function<Ticket, String> - transforms tickets into string reports.
     * Function<T,R> takes input of type T and produces output of type R.
     * <p>
     * Example usage:
     * <pre>
     *     Function<Ticket, String> summary = t -> t.getId() + ": " + t.getTitle();
     *     List<String> reports = generateReports(tickets, summary);
     *
     *     Function<Ticket, String> detailed = t -> String.format(
     *         "[%s] %s (Priority: %d, Status: %s)",
     *         t.getId(), t.getTitle(), t.getPriority(), t.getStatus()
     *     );
     *     List<String> detailedReports = generateReports(tickets, detailed);
     * </pre>
     *
     * @param tickets   list of tickets to transform
     * @param formatter function that converts a ticket to a string
     * @return list of formatted report strings
     */
    public List<String> generateReports(List<Ticket> tickets, Function<Ticket, String> formatter) {
        List<String> temp = new ArrayList<>();
        for (Ticket ticket : tickets) {
            temp.add(formatter.apply(ticket));
        }
        return temp;
    }

    /**
     * Perform an action on each ticket.
     * <p>
     * Demonstrates Consumer<Ticket> - performs side effects without returning a value.
     * Useful for logging, updating state, sending notifications, etc.
     * <p>
     * Example usage:
     * <pre>
     *     processEach(tickets, t -> System.out.println("Processing: " + t.getId()));
     *     processEach(tickets, t -> logger.log("Ticket " + t.getId() + " reviewed"));
     *     processEach(tickets, t -> emailService.notify(t.getAssignee()));
     * </pre>
     *
     * @param tickets list of tickets to process
     * @param action  action to perform on each ticket
     */
    public void processEach(List<Ticket> tickets, Consumer<Ticket> action) {
        for (Ticket ticket : tickets) {
            action.accept(ticket);
        }
    }

    /**
     * Generate test tickets using a factory supplier.
     * <p>
     * Demonstrates Supplier<Ticket> - creates objects without taking input.
     * Useful for lazy initialisation, factory patterns, and test data generation.
     * <p>
     * Example usage:
     * <pre>
     *     Supplier<Ticket> defaultFactory = () ->
     *         new Ticket("T-TEST", "Test Ticket", "Description", 3);
     *
     *     Supplier<Ticket> randomFactory = () ->
     *         new Ticket("T-" + UUID.randomUUID(), "Random", "Desc",
     *                    ThreadLocalRandom.current().nextInt(1, 6));
     *
     *     List<Ticket> testData = generateTestTickets(5, defaultFactory);
     * </pre>
     *
     * @param count   number of tickets to generate
     * @param factory supplier that creates tickets
     * @return list of generated tickets
     */
    public List<Ticket> generateTestTickets(int count, Supplier<Ticket> factory) {
        var testTickets = new ArrayList<Ticket>();
        for (int i = 0; i < count; i++) {
            testTickets.add(factory.get());
        }
        return testTickets;
    }

}
