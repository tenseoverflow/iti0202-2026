package ee.taltech.iti0202.ticket;

import ee.taltech.iti0202.ticket.streams.TicketProcessorDeclarative;
import ee.taltech.iti0202.ticket.streams.TicketProcessorImperative;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Demo class showing expected output for the PR09 FunctionalProgramming exercise.
 */
public class Main {

    /**
     * Main method.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Sample tickets
        List<Ticket> tickets =
                List.of(new Ticket("T-001", "Login broken", "Users cannot log in", 5, TicketStatus.OPEN, null),
                        new Ticket("T-002", "Slow dashboard", "Dashboard takes 10s to load", 3,
                                TicketStatus.IN_PROGRESS, "Alice"),
                        new Ticket("T-003", "Data export fails", "CSV export throws error", 4, TicketStatus.OPEN, null),
                        new Ticket("T-004", "Typo in footer", "Footer says 'Conact us'", 1, TicketStatus.RESOLVED,
                                "Bob"),
                        new Ticket("T-005", "API timeout", "External API calls timing out", 4, TicketStatus.OPEN,
                                "Alice"));

        // =====================================================================
        // TASK 1: TicketProcessor (custom functional interfaces + lambdas)
        // =====================================================================
        System.out.println("========== TASK 1: TicketProcessor ==========");
        TicketProcessor processor = new TicketProcessor();

        // High priority tickets (priority >= 4)
        System.out.println("\n--- High priority tickets ---");
        List<Ticket> highPriority = processor.getHighPriorityTickets(tickets);
        highPriority.forEach(System.out::println);
        // Ticket[T-001: Login broken (P5, OPEN, assigned to: unassigned)]
        // Ticket[T-003: Data export fails (P4, OPEN, assigned to: unassigned)]
        // Ticket[T-005: API timeout (P4, OPEN, assigned to: Alice)]

        // Urgent tickets (high priority AND open)
        System.out.println("\n--- Urgent tickets (high priority + open) ---");
        List<Ticket> urgent = processor.getUrgentTickets(tickets);
        urgent.forEach(System.out::println);
        // Same as above in this case, since all high-priority tickets are OPEN

        // Escalate all tickets (priority + 1)
        System.out.println("\n--- Escalated tickets ---");
        List<Ticket> escalated = processor.escalateAllTickets(tickets);
        escalated.forEach(System.out::println);
        // Ticket[T-001: Login broken (P6, OPEN, assigned to: unassigned)]
        // Ticket[T-002: Slow dashboard (P4, IN_PROGRESS, assigned to: Alice)]
        // ...

        // Assign unassigned tickets
        System.out.println("\n--- After assigning unassigned to Charlie ---");
        List<Ticket> assigned = processor.assignUnassignedTickets(tickets, "Charlie");
        assigned.forEach(System.out::println);
        // T-001 and T-003 now assigned to Charlie, others unchanged

        // Print all tickets (action/side-effect demo)
        System.out.println("\n--- Print summary ---");
        processor.printAllTickets(tickets);
        // [T-001] Login broken (P5)
        // [T-002] Slow dashboard (P3)
        // ...

        // Validation
        System.out.println("\n--- Validation ---");
        Ticket validTicket = new Ticket("T-010", "Valid ticket", "Has title and priority", 3);
        Ticket invalidTicket = new Ticket("T-011", "", "No title", 3);
        Ticket badPriority = new Ticket("T-012", "Bad priority", "Priority out of range", 0);
        System.out.println("Valid ticket: " + processor.isTicketValid(validTicket));     // true
        System.out.println("Empty title:  " + processor.isTicketValid(invalidTicket));   // false
        System.out.println("Bad priority: " + processor.isTicketValid(badPriority));     // false

        // =====================================================================
        // TASK 2: TicketAnalyzer (java.util.function interfaces)
        // =====================================================================
        System.out.println("\n========== TASK 2: TicketAnalyzer ==========");
        TicketAnalyzer analyzer = new TicketAnalyzer();

        // filterBy with Predicate
        System.out.println("\n--- Filter: resolved tickets ---");
        List<Ticket> resolved = analyzer.filterBy(tickets, t -> t.getStatus() == TicketStatus.RESOLVED);
        resolved.forEach(System.out::println);
        // Ticket[T-004: Typo in footer (P1, RESOLVED, assigned to: Bob)]

        // generateReports with Function
        System.out.println("\n--- Reports (Function<Ticket, String>) ---");
        Function<Ticket, String> reportFormat =
                t -> String.format("[%s] %s (Priority: %d, Status: %s)", t.getId(), t.getTitle(), t.getPriority(),
                        t.getStatus());
        List<String> reports = analyzer.generateReports(tickets, reportFormat);
        reports.forEach(System.out::println);
        // [T-001] Login broken (Priority: 5, Status: OPEN)
        // [T-002] Slow dashboard (Priority: 3, Status: IN_PROGRESS)
        // ...

        // processEach with Consumer
        System.out.println("\n--- Process each (Consumer) ---");
        analyzer.processEach(tickets, t -> System.out.println("Processing ticket: " + t.getId()));

        // generateTestTickets with Supplier
        System.out.println("\n--- Generated test tickets (Supplier) ---");
        Supplier<Ticket> factory = () -> new Ticket("T-TEST", "Test Ticket", "Auto-generated", 3);
        List<Ticket> generated = analyzer.generateTestTickets(3, factory);
        generated.forEach(System.out::println);
        // 3x Ticket[T-TEST: Test Ticket (P3, OPEN, assigned to: unassigned)]

        // =====================================================================
        // TASK 3: Streams — imperative vs declarative
        // =====================================================================
        System.out.println("\n========== TASK 3: Imperative vs Declarative ==========");
        TicketProcessorImperative imperative = new TicketProcessorImperative();
        TicketProcessorDeclarative declarative = new TicketProcessorDeclarative();

        // High priority
        System.out.println("\n--- High priority (imperative) ---");
        imperative.getHighPriorityTickets(tickets).forEach(System.out::println);
        System.out.println("--- High priority (declarative) ---");
        declarative.getHighPriorityTickets(tickets).forEach(System.out::println);

        // Ticket IDs
        System.out.println("\n--- Ticket IDs ---");
        System.out.println("Imperative: " + imperative.getTicketIds(tickets));
        System.out.println("Declarative: " + declarative.getTicketIds(tickets));
        // [T-001, T-002, T-003, T-004, T-005]

        // Count open tickets
        System.out.println("\n--- Open ticket count ---");
        System.out.println("Imperative: " + imperative.countOpenTickets(tickets));
        System.out.println("Declarative: " + declarative.countOpenTickets(tickets));
        // 3

        // Find first urgent ticket
        System.out.println("\n--- First urgent ticket ---");
        Ticket imperativeResult = imperative.findFirstUrgentTicket(tickets);
        Optional<Ticket> declarativeResult = declarative.findFirstUrgentTicket(tickets);
        System.out.println("Imperative: " + imperativeResult);
        System.out.println("Declarative: " + declarativeResult.orElse(null));
        // Ticket[T-001: Login broken (P5, OPEN, assigned to: unassigned)]

        // Total priority
        System.out.println("\n--- Total priority sum ---");
        System.out.println("Imperative: " + imperative.calculateTotalPriority(tickets));
        System.out.println("Declarative: " + declarative.calculateTotalPriority(tickets));
        // 17

        // High priority titles
        System.out.println("\n--- High priority titles ---");
        System.out.println("Imperative: " + imperative.getHighPriorityTicketTitles(tickets));
        System.out.println("Declarative: " + declarative.getHighPriorityTicketTitles(tickets));
        // [Login broken, Data export fails, API timeout]
    }
}
