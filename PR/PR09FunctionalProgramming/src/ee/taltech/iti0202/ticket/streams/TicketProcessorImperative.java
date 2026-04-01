package ee.taltech.iti0202.ticket.streams;

import ee.taltech.iti0202.ticket.Ticket;
import ee.taltech.iti0202.ticket.TicketStatus;

import java.util.ArrayList;
import java.util.List;

/**
 * Imperative (traditional loop-based) implementations for ticket processing.
 * <p>
 * This class demonstrates the classical way of processing collections using loops.
 * Each method here has a corresponding declarative version in TicketProcessorDeclarative
 * that accomplishes the same goal using the Stream API.
 * <p>
 * This class is meant to give you a comparison between loops and streams.
 * You can also use this class as an example of how a function should work.
 */
public class TicketProcessorImperative {

    /**
     * Get all tickets with priority 4 or higher.
     *
     * @param tickets list of tickets to filter
     * @return tickets with priority >= 4
     */
    public List<Ticket> getHighPriorityTickets(List<Ticket> tickets) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (ticket.getPriority() >= 4) {
                result.add(ticket);
            }
        }
        return result;
    }

    /**
     * Extract all ticket IDs from the list.
     *
     * @param tickets list of tickets
     * @return list of ticket IDs
     */
    public List<String> getTicketIds(List<Ticket> tickets) {
        List<String> ids = new ArrayList<>();
        for (Ticket ticket : tickets) {
            ids.add(ticket.getId());
        }
        return ids;
    }

    /**
     * Count how many tickets have OPEN status.
     *
     * @param tickets list of tickets
     * @return count of open tickets
     */
    public long countOpenTickets(List<Ticket> tickets) {
        int count = 0;
        for (Ticket ticket : tickets) {
            if (ticket.getStatus() == TicketStatus.OPEN) {
                count++;
            }
        }
        return count;
    }

    /**
     * Find the first urgent ticket (priority >= 4 AND status is OPEN).
     *
     * @param tickets list of tickets
     * @return first urgent ticket, or null if none found
     */
    public Ticket findFirstUrgentTicket(List<Ticket> tickets) {
        for (Ticket ticket : tickets) {
            if (ticket.getPriority() >= 4 && ticket.getStatus() == TicketStatus.OPEN) {
                return ticket;
            }
        }
        return null;
    }

    /**
     * Calculate the sum of all ticket priorities using traditional for loop.
     * <p>
     * Pattern: Initialize accumulator, loop, add to accumulator, return sum.
     *
     * @param tickets list of tickets
     * @return sum of all priorities
     */
    public int calculateTotalPriority(List<Ticket> tickets) {
        int sum = 0;
        for (Ticket ticket : tickets) {
            sum += ticket.getPriority();
        }
        return sum;
    }

    /**
     * Get titles of all high priority tickets (priority >= 4).
     *
     * @param tickets list of tickets
     * @return list of titles from high priority tickets
     */
    public List<String> getHighPriorityTicketTitles(List<Ticket> tickets) {
        List<String> titles = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (ticket.getPriority() >= 4) {
                titles.add(ticket.getTitle());
            }
        }
        return titles;
    }
}
