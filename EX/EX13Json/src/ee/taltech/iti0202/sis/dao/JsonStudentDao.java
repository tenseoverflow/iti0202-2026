package ee.taltech.iti0202.sis.dao;

import ee.taltech.iti0202.sis.domain.Student;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class JsonStudentDao implements StudentDao {

    private final Path filePath;

    /**
     * Constructor.
     *
     * @param filePath constructor
     */
    public JsonStudentDao(String filePath) {
        Path path = Path.of(filePath);
        if (!Files.exists(path)) {
            try {
                Files.createFile(path);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        this.filePath = path;
    }

    /**
     * @inheritDoc
     */
    @Override
    public List<Student> readAll() {
        return List.of();
    }

    /**
     * @inheritDoc
     */
    @Override
    public Optional<Student> findById(int id) {
        return Optional.empty();
    }

    /**
     * @inheritDoc
     */
    @Override
    public Optional<Student> findByStudentCode(String studentCode) {
        return Optional.empty();
    }

    /**
     * @inheritDoc
     */
    @Override
    public void save(Student student) {

    }

    /**
     * @inheritDoc
     */
    @Override
    public void remove(int id) {

    }
}
