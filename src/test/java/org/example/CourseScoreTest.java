package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseScoreTest {
    private final Department dept = new Department("computer science");
    private final Address address = new Address(10, "Main", "Montreal", Province.QC, "H2X1Y4");
    private final Student ali = new Student("ali martin", Gender.MALE, address, dept);
    private final Student maya = new Student("maya lee", Gender.FEMALE, address, dept);
    private final Course course = new Course("programming 1", 2.5, dept);

    @Test
    void calculatesAWeightedAverageForEachStudent() {
        course.registerStudent(ali);
        course.registerStudent(maya);
        course.addAssignment("Lab", 40);
        course.addAssignment("Exam", 60);

        Assignment lab = course.getAssignments().get(0);
        Assignment exam = course.getAssignments().get(1);
        lab.getScores().set(0, 80);
        exam.getScores().set(0, 90);
        lab.getScores().set(1, 75);
        exam.getScores().set(1, 76);

        assertArrayEquals(new int[]{86, 76}, course.calcStudentsAverage());
    }
    @Test
    void roundsOnlyTheFinalResult() {
        course.registerStudent(ali);
        course.addAssignment("Lab", 12.5);
        course.addAssignment("Exam", 87.5);
        course.getAssignments().get(0).getScores().set(0, 81);
        course.getAssignments().get(1).getScores().set(0, 85);

        // 81 x 0.125 + 85 x 0.875 = 84.5
        assertArrayEquals(new int[]{85}, course.calcStudentsAverage());
    }
    @Test
    void countsZeroAsARealScore() {
        course.addAssignment("Lab", 40);
        course.addAssignment("Exam", 60);
        ali.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 0);
        course.getAssignments().get(1).getScores().set(0, 100);

        assertArrayEquals(new int[]{60}, course.calcStudentsAverage());
    }
    @Test
    void returnsAnEmptyArrayWhenNobodyIsRegistered() {
        course.addAssignment("Exam", 100);

        assertArrayEquals(new int[0], course.calcStudentsAverage());
    }
}
