package ee.taltech.iti0202.scheduler;

import ee.taltech.iti0202.scheduler.process.Process;
import ee.taltech.iti0202.scheduler.scheduler.ProcessScheduler;
import ee.taltech.iti0202.scheduler.util.ProcessUtil;

import java.util.List;

public class Main {

    // Constants for process configuration
    private static final int P1_PRIORITY = 5;
    private static final int P1_WORK = 20;
    private static final int P2_PRIORITY = 3;
    private static final int TASK_PRIORITY = 2;
    private static final int TASK_WORK = 5;
    private static final int AGING_PRIORITY = 1;
    private static final int AGING_WORK = 30;
    private static final int AGING_ITERATIONS = 3;
    private static final int PROC_C_PRIORITY = 10;
    private static final int PROC_C_WORK = 50;
    private static final int PROC_D_PRIORITY = 20;
    private static final int PROC_D_WORK = 100;
    private static final int LOW_PRIORITY = 1;
    private static final int LOW_WORK = 5;
    private static final int MID_PRIORITY = 3;
    private static final int MID_WORK = 7;
    private static final int HIGH_PRIORITY = 5;
    private static final int HIGH_WORK = 4;

    static void main(String[] ignoredArgs) {
        // --- Process constructors ---
        System.out.println("=== Process constructors ===");
        Process p1 = new Process("A", P1_PRIORITY, P1_WORK); // name, priority, work
        Process p2 = new Process("B", P2_PRIORITY);     // work defaults to 10
        Process p3 = new Process("C");         // priority defaults to 1, work to 10
        System.out.println(p1.getName() + " prio=" + p1.getPriority() + " work=" + p1.getWorkRemaining());
        System.out.println(p2.getName() + " prio=" + p2.getPriority() + " work=" + p2.getWorkRemaining());
        System.out.println(p3.getName() + " prio=" + p3.getPriority() + " work=" + p3.getWorkRemaining());

        // --- doWork and isFinished ---
        System.out.println("\n=== doWork / isFinished ===");
        Process task = new Process("Task", TASK_PRIORITY, TASK_WORK);
        System.out.println("Finished before work: " + task.isFinished()); // false
        task.doWork(3);
        System.out.println("Work remaining after doWork(3): " + task.getWorkRemaining()); // 2
        task.doWork(10); // more than remaining -> clamps to 0
        System.out.println("Finished after doWork(10): " + task.isFinished()); // true

        // --- ageProcess ---
        System.out.println("\n=== ageProcess ===");
        Process aging = new Process("Aging", AGING_PRIORITY, AGING_WORK);
        for (int i = 0; i < AGING_ITERATIONS; i++) {
            aging.ageProcess();
            System.out.println("age=" + aging.getAge() + " priority=" + aging.getPriority());
        }
        // On 3rd call: priority bumped to 2, age resets to 0

        // --- ProcessUtil: sortByPriority and extractNames ---
        System.out.println("\n=== ProcessUtil: sortByPriority / extractNames ===");
        List<Process> unsorted = List.of(new Process("X", 1), new Process("Y", 5), new Process("Z", 3));
        List<Process> sorted = ProcessUtil.sortByPriority(unsorted);
        System.out.println("Sorted names: " + ProcessUtil.extractNames(sorted)); // [Y, Z, X]

        // --- ProcessUtil: getProcessTable ---
        System.out.println("\n=== ProcessUtil: getProcessTable ===");
        List<Process> tableProcs =
                List.of(new Process("C", PROC_C_PRIORITY, PROC_C_WORK), new Process("D", PROC_D_PRIORITY, PROC_D_WORK));
        System.out.print(ProcessUtil.getProcessTable(tableProcs));
        // Name | Prio | Work | Age
        // -----------------------
        // C | 10 | 50 | 0
        // D | 20 | 100 | 0

        System.out.println("Empty list table: " + ProcessUtil.getProcessTable(List.of())); // null

        // --- ProcessScheduler: step and runUntilDone ---
        System.out.println("\n=== ProcessScheduler ===");
        ProcessScheduler scheduler = new ProcessScheduler();
        scheduler.addProcess(new Process("Low", LOW_PRIORITY, LOW_WORK));
        scheduler.addProcess(new Process("Mid", MID_PRIORITY, MID_WORK));
        scheduler.addProcess(new Process("High", HIGH_PRIORITY, HIGH_WORK));

        System.out.println("Total work before: " + scheduler.totalWorkRemaining()); // 16
        System.out.println("First step picks: " + scheduler.step()); // High (prio 5)

        List<String> order = scheduler.runUntilDone();
        System.out.println("Execution order: " + order);
        System.out.println("Total work after: " + scheduler.totalWorkRemaining()); // 0

        // --- Empty scheduler ---
        System.out.println("\n=== Empty scheduler ===");
        ProcessScheduler empty = new ProcessScheduler();
        System.out.println("Step on empty: " + empty.step()); // null
    }
}
