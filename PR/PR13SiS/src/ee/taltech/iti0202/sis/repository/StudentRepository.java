package ee.taltech.iti0202.sis.repository;

import ee.taltech.iti0202.sis.dao.StudentDao;
import ee.taltech.iti0202.sis.domain.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository for managing student data.
 * Provides business logic for student operations.
 */
public class StudentRepository {

    private final StudentDao studentDao;

    /**
     * Creates a new student repository.
     *
     * @param studentDao the data access object for students
     */
    public StudentRepository(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    /**
     * Finds all students.
     *
     * @return list of all students
     */
    public List<Student> findAllStudents() {
        return studentDao.readAll();
    }

    /**
     * Finds a student by their ID.
     *
     * @param id the student ID
     * @return optional containing the student if found, empty otherwise
     */
    public Optional<Student> findStudentById(int id) {
        return studentDao.findById(id);
    }

    /**
     * Finds a student by their student code.
     *
     * @param studentCode the student code
     * @return optional containing the student if found, empty otherwise
     */
    public Optional<Student> findStudentByCode(String studentCode) {
        return studentDao.findByStudentCode(studentCode);
    }

    /**
     * Finds all students with a GPA above the specified threshold.
     *
     * @param gpa the GPA threshold
     * @return list of students with GPA above the threshold
     */
    public List<Student> findStudentsWithGpaAbove(double gpa) {
        var allStudn = findAllStudents();

        var tempy = new ArrayList<Student>();
        for (var stud : allStudn) {
            if (stud.calculateGpa() > gpa) {
                tempy.add(stud);
            }
        }
        return tempy;
    }

    /**
     * Finds all students in a specific major.
     *
     * @param major the major to search for
     * @return list of students in the major
     */
    public List<Student> findStudentsInMajor(String major) {
        var all = findAllStudents();

        return all.stream().filter(student -> student.getMajor().equals(major)).toList();
    }

    /**
     * Adds a grade to a student.
     *
     * @param studentCode the student code
     * @param subject     the subject name
     * @param value       the grade value
     */
    public void addGradeToStudent(String studentCode, String subject, int value) {
        var existingStudent = findStudentByCode(studentCode);

        if (existingStudent.isEmpty()) {
            throw new IllegalArgumentException();
        }

        existingStudent.get().addGrade(subject, value);

        save(existingStudent.get());
    }

    /**
     * Saves a student.
     *
     * @param student the student to save
     */
    public void save(Student student) {
        studentDao.save(student);
    }

    /**
     * Deletes a student.
     *
     * @param student the student to delete
     */
    public void delete(Student student) {
        studentDao.remove(student.getId());
    }

    /**
     * Deletes a student by their ID.
     *
     * @param id the student ID
     */
    public void delete(int id) {
        studentDao.remove(id);
    }

    /**
     * Generates the next available student ID.
     *
     * @return the next available ID
     */
    public int generateNextId() {
        int maxId = studentDao.readAll().stream().mapToInt(Student::getId).max().orElse(0);
        return maxId + 1;
    }

}
