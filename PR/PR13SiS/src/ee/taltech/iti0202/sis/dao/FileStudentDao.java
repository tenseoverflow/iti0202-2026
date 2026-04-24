package ee.taltech.iti0202.sis.dao;

import ee.taltech.iti0202.sis.domain.Student;

import java.util.List;
import java.util.Optional;

/**
 * File-based implementation of the StudentDao interface.
 * Stores student data in a file.
 */
public class FileStudentDao implements StudentDao {

    /**
     * Creates a new file-based student data access object.
     *
     * @param filePath the path to the file where student data is stored
     */
    public FileStudentDao(String filePath) {

    }

    @Override
    public List<Student> readAll() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public Optional<Student> findById(int id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public Optional<Student> findByStudentCode(String studentCode) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void save(Student student) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void remove(int id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

}
