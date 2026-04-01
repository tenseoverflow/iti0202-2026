package ee.taltech.iti0202.ticket.functions;

import ee.taltech.iti0202.ticket.Ticket;

/**
 * Represents a validation function for tickets.
 * <p>
 * This is a functional interface whose functional method is isValid(Ticket).
 * Used to check whether a ticket meets certain criteria or business rules.
 * <p>
 * Example usage:
 * <pre>
 *     TicketValidator hasTitle = ticket ->
 *         ticket.getTitle() != null && !ticket.getTitle().isEmpty();
 *     TicketValidator validPriority = ticket ->
 *         ticket.getPriority() >= 1 && ticket.getPriority() <= 5;
 * </pre>
 */
@FunctionalInterface
public interface TicketValidator {
    /**
     * Validate the given ticket.
     *
     * @param ticket the ticket to validate
     * @return true if the ticket is valid, false otherwise
     */
    boolean isValid(Ticket ticket);

}
