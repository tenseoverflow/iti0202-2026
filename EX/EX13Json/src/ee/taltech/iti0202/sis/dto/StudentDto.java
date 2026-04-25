package ee.taltech.iti0202.sis.dto;

import java.util.List;

/**
 * Data transfer object for a student with all their information.
 *
 * @param studentCode the student code
 * @param name        the student's name
 * @param major       the student's major
 * @param grades      list of the student's grades
 * @param gpa         the student's grade point average
 */
public record StudentDto(String studentCode, String name, String major, List<GradeDto> grades, double gpa) {

}
