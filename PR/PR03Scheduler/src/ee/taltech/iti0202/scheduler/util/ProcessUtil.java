package ee.taltech.iti0202.scheduler.util;

import ee.taltech.iti0202.scheduler.process.Process;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Utility class for working with Process objects.
 */
public final class ProcessUtil {

    private ProcessUtil() { }

    /**
     * Returns a string representing the given list of processes as a table.
     * <p>
     * The table contains four columns:
     * - Name: the name of the process
     * - Prio: the priority of the process
     * - Work: the remaining work of the process
     * - Age: the current age counter of the process
     * <p>
     * Each process in the list is displayed in a separate row, with values separated by " | ".
     * If the list is empty, return null.
     * <p>
     * Example
     * Name | Prio | Work | Age
     * -----------------------
     * C | 10 | 50 | 0
     * D | 20 | 100 | 0
     *
     * @param processes the list of Process objects to display
     * @return a string representing the table of processes, or null if the list is empty
     */
    public static String getProcessTable(List<Process> processes) {
        if (processes.isEmpty()) {
            return null;
        }

        StringBuilder processTable = new StringBuilder("Name | Prio | Work | Age\n-----------------------\n");

        for (Process i : processes) {
            processTable.append(i.getName()).append(" | ").append(i.getPriority()).append(" | ")
                    .append(i.getWorkRemaining()).append(" | ").append(i.getAge()).append("\n");
        }

        return processTable.toString();
    }

    /**
     * Return a new list containing all processes from the input list, sorted by descending priority (highest
     * priority first).
     * <p>
     * The original list is not modified.
     *
     * @param processes the list of Process objects to sort
     * @return a new list containing the same processes sorted by priority (highest first)
     */
    public static List<Process> sortByPriority(List<Process> processes) {
        List<Process> newList = new ArrayList<>(processes);

        newList.sort(Comparator.comparingInt(Process::getPriority).reversed());

        return newList;
    }

    /**
     * Return a list of names of the given processes.
     * <p>
     * The order of names in the returned list matches the order of processes
     * in the input list.
     *
     * @param processes the list of Process objects
     * @return a list of strings containing the names of each process
     */
    public static List<String> extractNames(List<Process> processes) {
        List<String> newList = new ArrayList<>();

        for (Process i : processes) {
            newList.add(i.getName());
        }

        Collections.sort(newList);

        return newList;
    }
}
