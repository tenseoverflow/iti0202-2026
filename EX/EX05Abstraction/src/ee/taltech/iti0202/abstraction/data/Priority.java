package ee.taltech.iti0202.abstraction.data;

/**
 * Priority level used for ordering records.
 */
public enum Priority {
    LOW(0), HIGH(1);

    private final int value;

    Priority(final int value) {
        this.value = value;
    }

    /**
     * Returns the numeric weight of the priority.
     *
     * @return priority weight
     */
    public int getValue() {
        return value;
    }
}

