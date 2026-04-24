package ee.taltech.iti0202.sorting.schools;

import ee.taltech.iti0202.sorting.location.Location;
import ee.taltech.iti0202.sorting.student.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public abstract class School implements Comparable<School> {
    private static final List<School> schools = new ArrayList<>();

    protected School(String name, Location location) {
    }
    public static void addSchool(School school) {
    }
    public static void clearSchools() {
        schools.clear();
    }
    public void addStudent(Student student) {
    }
    private int getPriority() {
        return 0;
    }

    @Override
    public int compareTo(School o) {
        return 0;
    }

    public static List<School> getSchools() {
        return null;
    }

    public static final Comparator<School> SCHOOL_COMPARATOR =
            Comparator.naturalOrder();

    public static final Comparator<School> GRADE_FULL_COMPARATOR =
            Comparator.naturalOrder();

    public static final Comparator<School> SCHOOL_NAME_COMPARATOR =
            Comparator.naturalOrder();

    public static final Comparator<School> MEDIAN_GRADE_COMPARATOR =
            Comparator.naturalOrder();

    public static final Comparator<School> BEST_STUDENT_COMPARATOR =
            Comparator.naturalOrder();

    public static final Comparator<School> BY_AVERAGE_GRADE =
            Comparator.naturalOrder();


    public String getName() {
        return null;
    }

    public Location getLocation() {
        return null;
    }

    public List<Student> getStudents() {
        return null;
    }
}
