package ee.taltech.iti0202.sis;

import ee.taltech.iti0202.sis.controller.StudentController;
import ee.taltech.iti0202.sis.dao.JsonStudentDao;
import ee.taltech.iti0202.sis.dao.StudentDao;
import ee.taltech.iti0202.sis.dto.AddGradeDto;
import ee.taltech.iti0202.sis.dto.StudentCreationDto;
import ee.taltech.iti0202.sis.dto.StudentDto;
import ee.taltech.iti0202.sis.repository.StudentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

public class StudentInfoSystem {

    private static final String DATA_FILE = "students.json";

    public static void main(String[] args) {
        // Clean up previous data for a fresh start
        try {
            Files.deleteIfExists(Paths.get(DATA_FILE));
        } catch (IOException e) {
            System.err.println("Error cleaning up file: " + e.getMessage());
        }

        // Instantiate the layers
        StudentDao studentDao = new JsonStudentDao(DATA_FILE);
        StudentRepository studentRepository = new StudentRepository(studentDao);
        StudentController studentController = new StudentController(studentRepository);

        // Create students using DTOs
        System.out.println("--- Creating students ---");
        StudentCreationDto student1Dto = new StudentCreationDto("231234", "Juhan Juurikas", "IT Systems Development");
        studentController.createStudent(student1Dto);

        StudentCreationDto student2Dto = new StudentCreationDto("235678", "Mari Maasikas", "Cyber Security");
        studentController.createStudent(student2Dto);
        System.out.println("Students created.\n");

        // Get all students and display them (in DTO form)
        System.out.println("--- All students in the system ---");
        List<StudentDto> allStudents = studentController.getAllStudents();
        allStudents.forEach(System.out::println);
        System.out.println();

        // Add a grade to a student
        System.out.println("--- Adding a grade to Juhan ---");
        AddGradeDto juhanGradeDto = new AddGradeDto("231234", "Programming", 5);
        studentController.addGradeToStudent(juhanGradeDto);

        // Get Juhan again to show the updated grade
        Optional<StudentDto> juhanUpdated = studentController.getStudentByCode("231234");
        juhanUpdated.ifPresent(juhan -> {
            System.out.println("Juhan's grades updated: " + juhan.grades());
            System.out.println("Juhan's new GPA: " + juhan.gpa() + "\n");
        });

        // Find students by GPA and major
        System.out.println("--- Finding students with GPA above 4.0 ---");
        List<StudentDto> highGpaStudents = studentController.getStudentsWithGpaAbove(4.0);
        highGpaStudents.forEach(System.out::println);
        System.out.println();

        System.out.println("--- Finding students in Programming major ---");
        List<StudentDto> dsStudents = studentController.getStudentsInMajor("Programming");
        dsStudents.forEach(System.out::println);
        System.out.println();

        // Delete a student
        System.out.println("--- Deleting Mari Maasikas ---");
        studentController.deleteStudentByCode("235678");
        System.out.println("Mari deleted.\n");

        // Verify deletion by showing all remaining students
        System.out.println("--- All students after deletion ---");
        List<StudentDto> remainingStudents = studentController.getAllStudents();
        remainingStudents.forEach(System.out::println);
        System.out.println();
    }

}
