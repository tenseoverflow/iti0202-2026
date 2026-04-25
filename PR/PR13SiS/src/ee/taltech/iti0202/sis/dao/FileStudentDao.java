package ee.taltech.iti0202.sis.dao;

import ee.taltech.iti0202.sis.domain.Student;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * File-based implementation of the StudentDao interface.
 * Stores student data in a file.
 */
public class FileStudentDao implements StudentDao {

    private final Path filePath;

    /**
     * Creates a new file-based student data access object.
     *
     * @param filePath the path to the file where student data is stored
     */
    public FileStudentDao(String filePath) {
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

    @Override
    public List<Student> readAll() {
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            List<Student> tempy = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                var splitty = line.split(",");

                var newStudent = getTheStudentHelper(splitty);

                tempy.add(newStudent);
            }

            return tempy;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static Student getTheStudentHelper(String[] splitty) {
        var newStudent = new Student(Integer.parseInt(splitty[0]), splitty[1], splitty[2], splitty[3]);

        if (splitty.length > 4) {
            var splittyGrades = splitty[4].split(";");

            for (var grade : splittyGrades) {
                if (grade.isBlank()) {
                    continue;
                }
                var yeshy = grade.split("=");
                newStudent.addGrade(yeshy[0], Integer.parseInt(yeshy[1]));
            }
        }
        return newStudent;
    }

    @Override
    public Optional<Student> findById(int id) {
        for (var student : readAll()) {
            if (student.getId() == id) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Student> findByStudentCode(String studentCode) {
        for (var student : readAll()) {
            if (student.getStudentCode().equals(studentCode)) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(Student student) {
        boolean updated = false;
        Path temp = Path.of("./temp");
        try (BufferedReader reader = Files.newBufferedReader(filePath);
             BufferedWriter writer = Files.newBufferedWriter(temp)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (getTheStudentHelper(line.split(",")).getId() == student.getId()) {
                    writer.write(formatStudentForFileHelper(student));
                    updated = true;
                } else {
                    writer.write(line);
                }
                writer.newLine();
            }
            if (!updated) {
                writer.write(formatStudentForFileHelper(student));
                writer.newLine();
            }
            Files.move(temp, filePath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private String formatStudentForFileHelper(Student student) {
        StringBuilder gradey = new StringBuilder();
        for (var grade : student.getGrades()) {
            if (!gradey.isEmpty()) {
                gradey.append(";");
            }

            gradey.append(grade.getSubject()).append("=").append(grade.getValue());
        }
        return student.getId() + "," + student.getStudentCode() + "," + student.getName() + "," + student.getMajor()
                + "," + gradey;
    }

    @Override
    public void remove(int id) {
        Optional<Student> findy = findById(id);

        if (findy.isEmpty()) {
            return;
        }

        var formatty = formatStudentForFileHelper(findy.get());

        try (BufferedReader reader = Files.newBufferedReader(filePath);
             BufferedWriter writer = Files.newBufferedWriter(Path.of("./temp"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.equals(formatty)) {
                    writer.write("");
                } else {
                    writer.write(line);
                }
                writer.newLine();
            }

            Files.move(Path.of("./temp"), filePath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
