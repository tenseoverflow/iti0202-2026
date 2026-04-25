package ee.taltech.iti0202.sis.controller;

import ee.taltech.iti0202.sis.domain.Student;
import ee.taltech.iti0202.sis.dto.AddGradeDto;
import ee.taltech.iti0202.sis.dto.GradeDto;
import ee.taltech.iti0202.sis.dto.StudentCreationDto;
import ee.taltech.iti0202.sis.dto.StudentDto;
import ee.taltech.iti0202.sis.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

/**
 * Controller for handling student-related operations.
 * Manages the flow between DTOs and domain objects.
 */
public class StudentController {

    private final StudentRepository studentRepository;

    /**
     * Creates a new student controller.
     *
     * @param studentRepository the student repository
     */
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Creates a new student.
     *
     * @param creationDTO the student creation data transfer object
     */
    public void createStudent(StudentCreationDto creationDTO) {
        int newId = studentRepository.generateNextId();
        Student newStudent = new Student(newId, creationDTO.studentCode(), creationDTO.name(), creationDTO.major());
        studentRepository.save(newStudent);
    }

    /**
     * Adds a grade to a student.
     *
     * @param dto the add grade data transfer object
     */
    public void addGradeToStudent(AddGradeDto dto) {
        studentRepository.addGradeToStudent(dto.studentCode(), dto.subject(), dto.value());
    }

    /**
     * Gets a student by their student code.
     *
     * @param studentCode the student code
     * @return the student data transfer object
     */
    public Optional<StudentDto> getStudentByCode(String studentCode) {
        var stud = studentRepository.findStudentByCode(studentCode);

        return stud.map(student -> new StudentDto(student.getStudentCode(), student.getName(), student.getMajor(),
                student.getGrades().stream().map(grade -> new GradeDto(grade.getSubject(), grade.getValue())).toList(),
                student.calculateGpa()));

    }

    /**
     * Gets all students.
     *
     * @return list of all students as data transfer objects
     */
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAllStudents().stream()
                .map(student -> new StudentDto(student.getStudentCode(), student.getName(), student.getMajor(),
                        student.getGrades().stream().map(grade -> new GradeDto(grade.getSubject(), grade.getValue()))
                                .toList(), student.calculateGpa())).toList();
    }

    /**
     * Gets all students with a GPA above the specified threshold.
     *
     * @param gpa the GPA threshold
     * @return list of students with GPA above the threshold as data transfer objects
     */
    public List<StudentDto> getStudentsWithGpaAbove(double gpa) {
        return studentRepository.findStudentsWithGpaAbove(gpa).stream()
                .map(student -> new StudentDto(student.getStudentCode(), student.getName(), student.getMajor(),
                        student.getGrades().stream().map(grade -> new GradeDto(grade.getSubject(), grade.getValue()))
                                .toList(), student.calculateGpa())).toList();
    }

    /**
     * Gets all students in a specific major.
     *
     * @param major the major to search for
     * @return list of students in the major as data transfer objects
     */
    public List<StudentDto> getStudentsInMajor(String major) {
        return studentRepository.findStudentsInMajor(major).stream()
                .map(student -> new StudentDto(student.getStudentCode(), student.getName(), student.getMajor(),
                        student.getGrades().stream().map(grade -> new GradeDto(grade.getSubject(), grade.getValue()))
                                .toList(), student.calculateGpa())).toList();
    }

    /**
     * Deletes a student by their student code.
     *
     * @param studentCode the student code
     */
    public void deleteStudentByCode(String studentCode) {
        var stud = studentRepository.findStudentByCode(studentCode);

        if (stud.isEmpty()) {
            return;
        }

        studentRepository.delete(stud.get());
    }

}
