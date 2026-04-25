package ee.taltech.iti0202.sis.dao;

import ee.taltech.iti0202.sis.domain.Student;

import java.util.List;
import java.util.Optional;

public interface StudentDao {

    /**
     * Reads all students from the data source.
     *
     * @return list of all students
     */
    List<Student> readAll();

    /**
     * Finds a student by their unique ID.
     *
     * @param id the student ID
     * @return optional containing the student if found, empty otherwise
     */
    Optional<Student> findById(int id);

    /**
     * Finds a student by their student code.
     *
     * @param studentCode the student code
     * @return optional containing the student if found, empty otherwise
     */
    Optional<Student> findByStudentCode(String studentCode);

    /**
     * Saves a student to the data source.
     * If the student already exists, updates it; otherwise creates a new entry.
     *
     * @param student the student to save
     */
    void save(Student student);

    /**
     * Removes a student from the data source by their ID.
     *
     * @param id the student ID
     */
    void remove(int id);

}
