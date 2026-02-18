package ee.taltech.iti0202.scheduler.process;

/**
 * Represents a process in a scheduler.
 */
public class Process {
    private final String name;
    private int priority;
    private int workRemaining;
    private int age;

    /**
     * Creates a new process with the specified name, priority, and work amount.
     * <p>
     * The initial age is set to 0.
     *
     * @param name          the name of the process
     * @param priority      the initial priority of the process
     * @param workRemaining the amount of work the process needs to complete
     */
    public Process(String name, int priority, int workRemaining) {
        this.name = name;
        this.priority = priority;
        this.workRemaining = workRemaining;
        this.age = 0;
    }

    /**
     * Creates a new process with the specified name and priority.
     * <p>
     * The default workRemaining is set to 10, and age is set to 0.
     *
     * @param name     the name of the process
     * @param priority the initial priority of the process
     */
    public Process(String name, int priority) {
        this(name, priority, 10);
    }

    /**
     * Creates a new process with the specified name.
     * <p>
     * The default priority is 1, workRemaining is 10, and age is set to 0.
     *
     * @param name the name of the process
     */
    public Process(String name) {
        this(name, 1, 10);
    }


    /**
     * Reduces the remaining work by the specified time slice.
     * <p>
     * After doing work, the age counter is reset to 0.
     * If the time slice exceeds the remaining work, workRemaining is set to 0.
     *
     * @param timeSlice the amount of work to perform
     */
    public void doWork(int timeSlice) {
        if (timeSlice < this.workRemaining) {
            this.workRemaining -= timeSlice;
        } else {
            this.workRemaining = 0;
        }

        this.age = 0;
    }

    /**
     * Increases the age counter of the process by 1.
     * <p>
     * If the age reaches 3, the process priority is increased by 1,
     * and the age counter is reset to 0.
     */
    public void ageProcess() {
        if (age >= 2) {
            this.priority++;
            this.age = 0;
        } else {
            this.age++;
        }
    }

    /**
     * Returns the name of the process.
     *
     * @return the name of the process
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the current priority of the process.
     *
     * @return the priority of the process
     */
    public int getPriority() {
        return this.priority;
    }

    /**
     * Returns the remaining work of the process.
     *
     * @return the work left for this process to complete
     */
    public int getWorkRemaining() {
        return this.workRemaining;
    }

    /**
     * Returns the current age counter of the process.
     *
     * @return the age counter
     */
    public int getAge() {
        return this.age;
    }

    /**
     * Checks whether the process has finished all its work.
     *
     * @return true if the work remaining is 0, false otherwise
     */
    public boolean isFinished() {
        return this.workRemaining <= 0;
    }
}
