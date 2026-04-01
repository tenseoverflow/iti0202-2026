package ee.taltech.iti0202.ticket;

import ee.taltech.iti0202.ticket.functions.TicketAction;
import ee.taltech.iti0202.ticket.functions.TicketFilter;
import ee.taltech.iti0202.ticket.functions.TicketTransformer;
import ee.taltech.iti0202.ticket.functions.TicketValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Processor for handling support tickets using functional interfaces.
 * <p>
 * This class demonstrates two layers:
 * 1. Generic helper methods (filterTickets, transformTickets, etc.)
 * 2. Business methods that use those helpers with lambdas
 */
public class TicketProcessor {

    // ============================================================================
    // Helper methods, do not change these!
    // ============================================================================

    /**
     * Process all tickets in the list using the given action.
     *
     * @param tickets List of tickets up for processing
     * @param action  Action function to be applied for processing
     */
    public void processAllTickets(List<Ticket> tickets, TicketAction action) {
        for (Ticket ticket : tickets) {
            action.process(ticket);
        }
    }

    /**
     * Filter tickets based on the given filter condition.
     *
     * @param tickets List of all tickets
     * @param filter  Filter function to be used
     * @return List of filtered tickets
     */
    public List<Ticket> filterTickets(List<Ticket> tickets, TicketFilter filter) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (filter.matches(ticket)) {
                result.add(ticket);
            }
        }
        return result;
    }

    /**
     * Transform all tickets using the given transformer.
     *
     * @param tickets     List of tickets to be transformed
     * @param transformer Transformer function to be used
     * @return List of transformed tickets
     */
    public List<Ticket> transformTickets(List<Ticket> tickets, TicketTransformer transformer) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket ticket : tickets) {
            result.add(transformer.transform(ticket));
        }
        return result;
    }

    /**
     * Validate a ticket using the given validator.
     *
     * @param ticket    Ticket to be validated
     * @param validator Validator function to be used for validating
     * @return True if ticket is valid, false otherwise
     */
    public boolean validateTicket(Ticket ticket, TicketValidator validator) {
        return validator.isValid(ticket);
    }

    // ============================================================================
    // Finish the methods below!
    // ============================================================================

    /**
     * Get all tickets with priority 4 or higher.
     * Demonstrates simple lambda expression with boolean return.
     *
     * @param tickets list of tickets
     * @return tickets with high priority (4 or 5)
     */
    public List<Ticket> getHighPriorityTickets(List<Ticket> tickets) {
        return filterTickets(tickets, t -> t.getPriority() >= 4);
    }

    /**
     * Get urgent tickets (high priority AND open status).
     * Demonstrates combining filters using the .and() default method.
     *
     * @param tickets list of tickets
     * @return tickets that are both high priority and open
     */
    public List<Ticket> getUrgentTickets(List<Ticket> tickets) {
        TicketFilter isUrgent = ticket -> ticket.getPriority() >= 4;
        TicketFilter isOpen = ticket -> ticket.getStatus().equals(TicketStatus.OPEN);

        TicketFilter isUrgentAndOpen = isUrgent.and(isOpen);

        return filterTickets(tickets, isUrgentAndOpen);
    }

    /**
     * Escalate all tickets by increasing their priority by 1.
     * Demonstrates transformation lambda that creates new objects.
     *
     * @param tickets list of tickets to escalate
     * @return new list with escalated tickets
     */
    public List<Ticket> escalateAllTickets(List<Ticket> tickets) {
        return transformTickets(tickets,
                ticket -> new Ticket(ticket.getId(), ticket.getTitle(), ticket.getDescription(),
                        ticket.getPriority() + 1, ticket.getStatus(), ticket.getAssignee()));
    }

    /**
     * Assign all unassigned tickets to the given person.
     * Demonstrates conditional transformation using lambda with block body.
     *
     * @param tickets  list of tickets
     * @param assignee person to assign unassigned tickets to
     * @return new list with assignments applied
     */
    public List<Ticket> assignUnassignedTickets(List<Ticket> tickets, String assignee) {
        return transformTickets(tickets,
                ticket -> new Ticket(ticket.getId(), ticket.getTitle(), ticket.getDescription(), ticket.getPriority(),
                        ticket.getStatus(), ticket.getAssignee() == null ? assignee : ticket.getAssignee()));
    }

    /**
     * Print summary of all tickets to console.
     * Demonstrates action lambda (void return, side effects).
     *
     * @param tickets list of tickets to print
     */
    public void printAllTickets(List<Ticket> tickets) {
        processAllTickets(tickets, ticket -> System.out.println(
                "[" + ticket.getId() + "] " + ticket.getTitle() + " (P" + ticket.getPriority() + ")"));
    }

    /**
     * Validate that a ticket is ready for processing.
     * A ticket is valid if:
     * - Has non-empty title
     * - Priority is between 1 and 5
     * <p>
     * Demonstrates multi-condition validation with block body.
     *
     * @param ticket the ticket to validate
     * @return true if valid, false otherwise
     */
    public boolean isTicketValid(Ticket ticket) {
        TicketValidator hasNonEmptyTitle =
                ticket1 -> (!(ticket1.getTitle() == null) || !(ticket1.getTitle().isEmpty()));

        TicketValidator hasPriorityBetween1And5 = ticket1 -> (ticket1.getPriority() <= 5 && ticket1.getPriority() >= 1);

        return validateTicket(ticket, hasNonEmptyTitle) && validateTicket(ticket, hasPriorityBetween1And5);
    }
}
