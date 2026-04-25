package ee.taltech.iti0202.sis.dto;

/**
 * Data transfer object for creating a new student.
 *
 * @param studentCode the student code
 * @param name        the student's name
 * @param major       the student's major
 */
public record StudentCreationDto(String studentCode, String name, String major) {

}
