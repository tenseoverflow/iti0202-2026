package ee.taltech.iti0202.sis.dto;

/**
 * Data transfer object for adding a grade to a student.
 *
 * @param studentCode the student code
 * @param subject     the subject name
 * @param value       the grade value
 */
public record AddGradeDto(String studentCode, String subject, int value) {

}
