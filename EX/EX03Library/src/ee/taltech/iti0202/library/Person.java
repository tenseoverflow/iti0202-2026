package ee.taltech.iti0202.library;

import java.util.Objects;

/**
 * Represents a library member.
 * Each person has a unique member ID that is automatically generated.
 */
public class Person {
    private static int nextMemberId = 1;
    private final String name;
    private final int memberId;

    /**
     * Creates a new library member with the given name.
     *
     * @param name person's name
     */
    public Person(String name) {
        this.name = name;
        this.memberId = getAndIncrementMemberId();
    }

    /**
     * Returns the next member ID and increments it by one.
     * Used for generating unique member IDs.
     *
     * @return next available member ID
     */
    public static int getAndIncrementMemberId() {
        return nextMemberId++;
    }

    /**
     * Returns the person's name.
     *
     * @return person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the person's unique member ID.
     *
     * @return member ID
     */
    public int getMemberId() {
        return memberId;
    }

    /**
     * Returns a string representation of the person.
     *
     * @return string containing person details
     */
    @Override
    public String toString() {
        return "Person{" + "name='" + name + '\'' + ", memberId=" + memberId + '}';
    }

    /**
     * Checks if two persons are the same based on name and member id
     *
     * @return true if persons are the same based on said rules, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o instanceof Person other) {
            return this.name.equals(other.name) && this.memberId == other.memberId;
        }
        return false;
    }

    /**
     * Returns hash code of person based on name and member id
     *
     * @return numerical hash code of person
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, memberId);
    }
}
