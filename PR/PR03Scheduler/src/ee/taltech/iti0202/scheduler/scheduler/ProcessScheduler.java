package ee.taltech.iti0202.scheduler.scheduler;

import ee.taltech.iti0202.scheduler.process.Process;

import java.util.ArrayList;
import java.util.List;

import static ee.taltech.iti0202.scheduler.util.ProcessUtil.sortByPriority;

/**
 * A simple scheduler for managing processes.
 * <p>
 * Processes have a name, priority, remaining work, and age.
 * The scheduler selects the next process to run based on priority.
 * Low-priority processes are prevented from starvation using ageing.
 */
public class ProcessScheduler {

    private static final int TIME_SLICE = 3;
    private final List<Process> processes = new ArrayList<>();

    /**
     * Adds a process to the scheduler.
     *
     * @param p the process to add
     */
    public void addProcess(Process p) {
        processes.add(p);
    }

    /**
     * Returns a copy of the list of processes currently in the scheduler.
     *
     * @return a list of processes
     */
    public List<Process> getProcesses() {
        return processes;
    }

    /**
     * Executes a single scheduling step.
     * <p>
     * The scheduler picks the next process based on highest priority, executes it
     * for a fixed time slice (3), applies ageing to other processes, and
     * removes any finished processes.
     *
     * @return the name of the process that was executed, or null if no process was available
     */
    public String step() {
        List<Process> sortedProcesses = new ArrayList<>(sortByPriority(getProcesses()));

        if (sortedProcesses.isEmpty()) {
            return null;
        }

        sortedProcesses.getFirst().doWork(TIME_SLICE);

        for (int i = 0; i < sortedProcesses.size(); i++) {
            if (i > 0) {
                sortedProcesses.get(i).ageProcess();
            }

            if (sortedProcesses.get(i).isFinished()) {
                processes.remove(sortedProcesses.get(i));
            }
        }

        return sortedProcesses.getFirst().getName();
    }

    /**
     * Runs the scheduler until all processes are finished.
     * <p>
     * Executes steps repeatedly and records the order in which processes were executed.
     *
     * @return a list of process names in the order they were executed
     */
    public List<String> runUntilDone() {
        List<String> doneProcesses = new ArrayList<>();

        while (!processes.isEmpty()) {
            doneProcesses.add(step());
        }

        return doneProcesses;
    }

    /**
     * Returns the total remaining work of all processes in the scheduler.
     *
     * @return sum of workRemaining of all unfinished processes
     */
    public int totalWorkRemaining() {
        int sum = 0;
        for (Process i : processes) {
            sum += i.getWorkRemaining();
        }
        return sum;
    }
}
