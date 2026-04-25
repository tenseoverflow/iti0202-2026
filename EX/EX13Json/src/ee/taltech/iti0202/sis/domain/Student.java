package ee.taltech.iti0202.sis.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a student in the student information system.
 */
public class Student {

    private final int id;
    private final String studentCode;
    private final String name;
    private final String major;
    private List<Grade> grades = new ArrayList<>();

    /**
     * Creates a new student.
     *
     * @param id          the unique student ID (must be positive)
     * @param studentCode the student code
     * @param name        the student's name
     * @param major       the student's major
     * @throws IllegalArgumentException if id is not positive, or if any string parameter is null or blank
     */
    public Student(int id, String studentCode, String name, String major) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be positive.");
        }
        if (studentCode == null || studentCode.isBlank()) {
            throw new IllegalArgumentException("Student code must not be empty.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (major == null || major.isBlank()) {
            throw new IllegalArgumentException("Major cannot be empty.");
        }

        this.id = id;
        this.studentCode = studentCode;
        this.name = name;
        this.major = major;
    }

    /**
     * Student.
     *
     * @param id          id
     * @param studentCode student code
     * @param name        name
     * @param major       major
     * @param grades      grades
     */
    @JsonCreator
    public Student(@JsonProperty("id") int id, @JsonProperty("studentCode") String studentCode,
                   @JsonProperty("name") String name, @JsonProperty("major") String major,
                   @JsonProperty("grades") List<Grade> grades) {
        this(id, studentCode, name, major);
        this.grades = grades;
    }

    /**
     * Gets the student's ID.
     *
     * @return the student ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the student's code.
     *
     * @return the student code
     */
    public String getStudentCode() {
        return studentCode;
    }

    /**
     * Gets the student's name.
     *
     * @return the student name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the student's major.
     *
     * @return the student major
     */
    public String getMajor() {
        return major;
    }

    /**
     * Gets an unmodifiable list of the student's grades.
     *
     * @return unmodifiable list of grades
     */
    public List<Grade> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    /**
     * Adds a grade for a subject. If a grade for the subject already exists, it is replaced.
     *
     * @param subject the subject name
     * @param value   the grade value
     */
    public void addGrade(String subject, int value) {
        grades.removeIf(g -> g.getSubject().equalsIgnoreCase(subject));
        grades.add(new Grade(subject, value));
    }

    /**
     * Calculates the student's GPA (grade point average).
     *
     * @return the GPA, or 0.0 if the student has no grades
     */
    public double calculateGpa() {
        return grades.stream().mapToDouble(Grade::getValue).average().orElse(0.0);
    }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', major='%s', GPA=%.2f}", id, name, major, calculateGpa());
    }

}
