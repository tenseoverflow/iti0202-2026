package ee.taltech.iti0202.ticket.functions;

import ee.taltech.iti0202.ticket.Ticket;

/**
 * Represents a transformation function that converts one ticket to another.
 * <p>
 * This is a functional interface whose functional method is transform(Ticket).
 * Typically used to create modified versions of tickets (e.g., escalating priority,
 * changing status, reassigning).
 * <p>
 * Example usage:
 * <pre>
 *     TicketTransformer escalate = ticket ->
 *         new Ticket(ticket.getId(), ticket.getTitle(), ticket.getDescription(),
 *                    ticket.getPriority() + 1, ticket.getStatus(), ticket.getAssignee());
 * </pre>
 */
@FunctionalInterface
public interface TicketTransformer {
    /**
     * Transform the given ticket into a new ticket.
     *
     * @param ticket the ticket to transform
     * @return the transformed ticket
     */
    Ticket transform(Ticket ticket);

}
