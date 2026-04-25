package ee.taltech.iti0202.sis.dto;

/**
 * Data transfer object for a grade.
 *
 * @param subject the subject name
 * @param value   the grade value
 */
public record GradeDto(String subject, int value) {

}
