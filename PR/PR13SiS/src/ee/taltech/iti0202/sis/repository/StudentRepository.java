package ee.taltech.iti0202.sis.repository;

import ee.taltech.iti0202.sis.dao.StudentDao;
import ee.taltech.iti0202.sis.domain.Student;

import java.util.List;
import java.util.Optional;

/**
 * Repository for managing student data.
 * Provides business logic for student operations.
 */
public class StudentRepository {

    private StudentDao studentDao;

    /**
     * Creates a new student repository.
     *
     * @param studentDao the data access object for students
     */
    public StudentRepository(StudentDao studentDao) {

    }

    /**
     * Finds all students.
     *
     * @return list of all students
     */
    public List<Student> findAllStudents() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Finds a student by their ID.
     *
     * @param id the student ID
     * @return optional containing the student if found, empty otherwise
     */
    public Optional<Student> findStudentById(int id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Finds a student by their student code.
     *
     * @param studentCode the student code
     * @return optional containing the student if found, empty otherwise
     */
    public Optional<Student> findStudentByCode(String studentCode) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Finds all students with a GPA above the specified threshold.
     *
     * @param gpa the GPA threshold
     * @return list of students with GPA above the threshold
     */
    public List<Student> findStudentsWithGpaAbove(double gpa) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Finds all students in a specific major.
     *
     * @param major the major to search for
     * @return list of students in the major
     */
    public List<Student> findStudentsInMajor(String major) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Adds a grade to a student.
     *
     * @param studentCode the student code
     * @param subject the subject name
     * @param value the grade value
     */
    public void addGradeToStudent(String studentCode, String subject, int value) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Saves a student.
     *
     * @param student the student to save
     */
    public void save(Student student) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Deletes a student.
     *
     * @param student the student to delete
     */
    public void delete(Student student) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Deletes a student by their ID.
     *
     * @param id the student ID
     */
    public void delete(int id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Generates the next available student ID.
     *
     * @return the next available ID
     */
    public int generateNextId() {
        int maxId = studentDao.readAll().stream()
                .mapToInt(Student::getId)
                .max()
                .orElse(0);
        return maxId + 1;
    }

}
