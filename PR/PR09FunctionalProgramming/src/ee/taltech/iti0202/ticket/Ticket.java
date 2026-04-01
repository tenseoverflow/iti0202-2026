package ee.taltech.iti0202.ticket;

/**
 * Represents a support ticket in a helpdesk system.
 * <p>
 * Tickets are used to track customer issues, feature requests, and bugs.
 * Each ticket has a priority level (1-5, where 5 is highest) and a status
 * indicating its current state in the workflow.
 */
public class Ticket {
    private final String id;
    private final String title;
    private final String description;
    private final int priority;
    private final TicketStatus status;
    private final String assignee;

    /**
     * Creates a new ticket.
     *
     * @param id          unique ticket identifier
     * @param title       short summary of the issue
     * @param description detailed description
     * @param priority    priority level (1-5, where 5 is highest)
     * @param status      current status
     * @param assignee    person assigned to this ticket (can be null if unassigned)
     */
    public Ticket(String id, String title, String description, int priority, TicketStatus status, String assignee) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.assignee = assignee;
    }

    /**
     * Creates a new ticket with OPEN status and no assignee.
     *
     * @param id          unique ticket identifier
     * @param title       short summary of the issue
     * @param description detailed description
     * @param priority    priority level (1-5)
     */
    public Ticket(String id, String title, String description, int priority) {
        this(id, title, description, priority, TicketStatus.OPEN, null);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public String getAssignee() {
        return assignee;
    }

    @Override
    public String toString() {
        return String.format("Ticket[%s: %s (P%d, %s, assigned to: %s)]", id, title, priority, status,
                assignee != null ? assignee : "unassigned");
    }
}
