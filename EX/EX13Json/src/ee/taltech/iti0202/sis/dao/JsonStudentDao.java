package ee.taltech.iti0202.sis.dao;

import ee.taltech.iti0202.sis.domain.Student;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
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
                Files.write(path, "{}".getBytes());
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
        try {
            if (Files.size(filePath) == 0) {
                return List.of();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        ObjectMapper mapper = new ObjectMapper();
        File file = new File(filePath.toString());

        return mapper.readValue(file, mapper.getTypeFactory().constructCollectionType(List.class, Student.class));
    }

    /**
     * @inheritDoc
     */
    @Override
    public Optional<Student> findById(int id) {
        var read = readAll();

        for (var student : read) {
            if (student.getId() == id) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    /**
     * @inheritDoc
     */
    @Override
    public Optional<Student> findByStudentCode(String studentCode) {
        var read = readAll();

        for (var student : read) {
            if (student.getStudentCode().equals(studentCode)) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    /**
     * @inheritDoc
     */
    @Override
    public void save(Student student) {
        var records = readAll();

        List<Student> tempy = new ArrayList<>();
        boolean done = false;
        for (var record : records) {
            if (record.getId() == student.getId()) {
                tempy.add(student);
                done = true;
            } else {
                tempy.add(record);
            }
        }

        if (!done) {
            tempy.add(student);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.isEnabled(SerializationFeature.INDENT_OUTPUT);
        File file = new File(filePath.toString());

        System.out.println("tempy = " + tempy);

        mapper.writeValue(file, tempy);
    }

    /**
     * @inheritDoc
     */
    @Override
    public void remove(int id) {
        var student = findById(id);

        if (student.isEmpty()) {
            throw new IllegalArgumentException();
        }

        var records = readAll();

        List<Student> tempy = new ArrayList<>();
        for (var record : records) {
            if (record.getId() == student.get().getId()) {
                continue;
            }
            tempy.add(record);
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.isEnabled(SerializationFeature.INDENT_OUTPUT);
        File file = new File(filePath.toString());

        mapper.writeValue(file, tempy);
    }
}
