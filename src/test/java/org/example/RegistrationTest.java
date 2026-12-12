package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegistrationTest {
    private final Department dept = new Department("computer science");
    private final Address address = new Address(10, "Main", "Montreal",
            Province.QC, "H2X1Y4");
    private final Student ali = new Student("ali martin", Gender.MALE, address, dept);
    private final Student maya = new Student("maya lee", Gender.FEMALE, address, dept);
    private final Course course = new Course("programming 1", 2.5, dept);
    @Test
    void createsIdsAndFormatsNames() {
        assertTrue(ali.getStudentId().matches("S[0-9]{6}"));
        assertNotEquals(ali.getStudentId(), maya.getStudentId());
        assertTrue(course.getCourseId().matches("C-" + dept.getDepartmentId() + "-[0-9]{2}"));
        assertEquals("Ali Martin", ali.getStudentName());
        assertEquals("Programming 1", course.getCourseName());
        assertTrue(ali.getRegisteredCourses().isEmpty());
    }
    @Test
    void registrationUpdatesBothListsOnlyOnce() {
        course.addAssignment("Lab", 40);
        assertTrue(ali.registerCourse(course));
        assertFalse(ali.registerCourse(course));
        assertFalse(course.registerStudent(ali));

        assertEquals(1, ali.getRegisteredCourses().size());
        assertEquals(course, ali.getRegisteredCourses().get(0));
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(ali, course.getRegisteredStudents().get(0));
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
        assertEquals(1, course.getFinalScores().size());
        assertNull(course.getFinalScores().get(0));
    }
    @Test
    void droppingOneStudentKeepsTheOtherStudentsScores() {
        course.addAssignment("Lab", 100);
        course.registerStudent(ali);
        course.registerStudent(maya);
        Assignment lab = course.getAssignments().get(0);
        lab.getScores().set(0, 70);
        lab.getScores().set(1, 95);
        course.getFinalScores().set(1, 95);

        assertTrue(ali.dropCourse(course));
        assertFalse(ali.dropCourse(course));
        assertTrue(ali.getRegisteredCourses().isEmpty());
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(maya, course.getRegisteredStudents().get(0));
        assertEquals(95, lab.getScores().get(0));
        assertEquals(95, course.getFinalScores().get(0));
    }
    @Test
    void addsAssignmentsAfterRegistrationAndChecksWeights() {
        assertTrue(course.registerStudent(ali));
        assertTrue(course.addAssignment("Lab", 40));
        assertFalse(course.isAssignmentWeightValid());
        assertTrue(course.addAssignment("Exam", 60));
        assertTrue(course.isAssignmentWeightValid());
        assertNull(course.getAssignments().get(1).getScores().get(0));
    }
    @Test
    void displaysStudentAndCourseDetails() {
        ali.registerCourse(course);
        assertEquals(ali.getStudentId() + ", Ali Martin, Computer Science",
                ali.toSimplifiedString());
        assertEquals(course.getCourseId() + ", Programming 1, 2.5, Computer Science",
                course.toSimplifiedString());
        assertTrue(course.toString().contains(ali.toSimplifiedString()));
        assertTrue(ali.toString().contains(course.getCourseId() + ", Programming 1, Computer Science"));
    }
}
