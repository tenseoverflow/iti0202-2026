package ee.taltech.iti0202.ticket.functions;

import ee.taltech.iti0202.ticket.Ticket;

/**
 * Represents an action that can be performed on a ticket.
 * <p>
 * This is a functional interface whose functional method is process(Ticket).
 * It can be implemented using lambda expressions or method references.
 * <p>
 * Example usage:
 * <pre>
 *     TicketAction logTicket = ticket -> System.out.println(ticket.getTitle());
 *     TicketAction assignToJohn = ticket -> ticket.setAssignee("John");
 * </pre>
 */
@FunctionalInterface
public interface TicketAction {
    /**
     * Process the given ticket by performing some action on it.
     *
     * @param ticket the ticket to process
     */
    void process(Ticket ticket);

}
