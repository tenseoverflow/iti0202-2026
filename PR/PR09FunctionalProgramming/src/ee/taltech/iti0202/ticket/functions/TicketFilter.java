package ee.taltech.iti0202.ticket.functions;

import ee.taltech.iti0202.ticket.Ticket;

/**
 * Represents a predicate (boolean-valued function) for filtering tickets.
 * <p>
 * This is a functional interface whose functional method is matches(Ticket).
 * <p>
 * Example usage:
 * <pre>
 *     TicketFilter highPriority = ticket -> ticket.getPriority() >= 4;
 *     TicketFilter openTickets = ticket -> ticket.getStatus() == TicketStatus.OPEN;
 *     TicketFilter urgent = highPriority.and(openTickets);
 * </pre>
 */
@FunctionalInterface
public interface TicketFilter {
    /**
     * Test whether the ticket matches this filter.
     *
     * @param ticket the ticket to test
     * @return true if the ticket matches, false otherwise
     */
    boolean matches(Ticket ticket);

    /**
     * Returns a composed filter that represents a logical AND of this
     * filter and another.
     *
     * @param other the other filter to combine with
     * @return a composed filter
     */
    default TicketFilter and(TicketFilter other) {
        return (ticket) -> this.matches(ticket) && other.matches(ticket);
    }

}
