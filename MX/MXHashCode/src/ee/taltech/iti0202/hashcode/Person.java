package ee.taltech.iti0202.hashcode;

import java.util.Objects;

public class Person {
    private String firstName;
    private String lastName;
    private String middleName;
    private int age;

    /**
     * Instantiates a new Person.
     *
     * @param firstName  the first name
     * @param middleName the middle name
     * @param lastName   the last name
     * @param age        the age
     */
    public Person(String firstName, String middleName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.age = age;
    }
}
