package ee.taltech.iti0202.ticket.streams;

import ee.taltech.iti0202.ticket.Ticket;
import ee.taltech.iti0202.ticket.TicketStatus;

import java.util.List;
import java.util.Optional;

/**
 * Declarative (stream-based) implementations for ticket processing.
 * <p>
 * This class demonstrates a cleaner way of processing collections using the Stream API.
 * Each method here accomplishes the same goal as the corresponding method in
 * TicketProcessorImperative, but using streams instead of loops.
 * <p>
 * All methods in this class have to be implemented using Stream API.
 * Tests will fail if not done so!
 */
public class TicketProcessorDeclarative {

    /**
     * Get all tickets with priority 4 or higher.
     * <p>
     * Demonstrates:
     * - filter(): keeps only elements matching the predicate
     * - collect(): terminal operation that gathers results into a collection
     *
     * @param tickets list of tickets to filter
     * @return tickets with priority >= 4
     */
    public List<Ticket> getHighPriorityTickets(List<Ticket> tickets) {
        return tickets.stream().filter(ticket -> ticket.getPriority() >= 4).toList();
    }

    /**
     * Extract all ticket IDs from the list.
     * <p>
     * Demonstrates:
     * - map(): transforms each element (Ticket -> String)
     * - Method reference (Ticket::getId) as alternative to lambda (t -> t.getId())
     * <p>
     * Note: Method references are encouraged when the lambda just calls a single method.
     *
     * @param tickets list of tickets
     * @return list of ticket IDs
     */
    public List<String> getTicketIds(List<Ticket> tickets) {
        return tickets.stream().map(Ticket::getId).toList();
    }

    /**
     * Count how many tickets have OPEN status.
     * <p>
     * Demonstrates:
     * - count(): terminal operation that returns the number of elements
     * - Returns long (not int) - standard for count operations
     *
     * @param tickets list of tickets
     * @return count of open zazatickets
     */
    public long countOpenTickets(List<Ticket> tickets) {
        return tickets.stream().filter(ticket -> ticket.getStatus() == TicketStatus.OPEN).count();
    }

    /**
     * Find the first urgent ticket (priority >= 4 AND status is OPEN).
     * <p>
     * Demonstrates:
     * - findFirst(): terminal operation that returns Optional<T>
     * - Optional: container that may or may not contain a value (modern null-safety)
     * - Multiple filters can be chained (each narrows down the stream)
     * <p>
     * Alternative: Could use single filter with && condition
     * .filter(t -> t.getPriority() >= 4 && t.getStatus() == TicketStatus.OPEN)
     * <p>
     * Note: Returns Optional<Ticket> instead of null - caller uses .isPresent(), .orElse(), etc.
     *
     * @param tickets list of tickets
     * @return Optional containing first urgent ticket, or empty Optional if none found
     */
    public Optional<Ticket> findFirstUrgentTicket(List<Ticket> tickets) {
        return tickets.stream().filter(ticket -> (ticket.getStatus() == TicketStatus.OPEN && ticket.getPriority() >= 4))
                .findFirst();
    }

    /**
     * Calculate the sum of all ticket priorities.
     * <p>
     * Demonstrates:
     * - mapToInt(): converts stream to IntStream (specialized primitive stream)
     * - sum(): terminal operation on IntStream that adds all elements
     * - Method reference (Ticket::getPriority) for clean syntax
     * <p>
     * Why mapToInt instead of map?
     * - IntStream has optimized numeric operations (sum, average, max, min)
     * - Avoids boxing/unboxing overhead
     * - More efficient for large datasets
     *
     * @param tickets list of tickets
     * @return sum of all priorities
     */
    public int calculateTotalPriority(List<Ticket> tickets) {
        return tickets.stream().mapToInt(Ticket::getPriority).sum();
    }

    /**
     * Get titles of all high priority tickets (priority >= 4).
     * <p>
     * Demonstrates:
     * - Chaining multiple intermediate operations (filter then map)
     * - Pipeline: stream -> filter -> map -> collect
     * - This is a common pattern: filter some elements, then transform them
     * <p>
     * Read as: "From tickets, keep those with high priority, extract their titles, collect to list"
     *
     * @param tickets list of tickets
     * @return list of titles from high priority tickets
     */
    public List<String> getHighPriorityTicketTitles(List<Ticket> tickets) {
        return tickets.stream().filter(ticket -> ticket.getPriority() >= 4).map(Ticket::getTitle).toList();
    }
}
