package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Course {
    @EqualsAndHashCode.Include
    private final String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private final List<Assignment> assignments = new ArrayList<>();
    private final List<Student> registeredStudents = new ArrayList<>();
    private final List<Integer> finalScores = new ArrayList<>();
    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        setCourseName(courseName);
        this.credits = credits;
        this.department = department;
    }
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);
        return true;
    }
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        Collections.fill(finalScores, null);
        return true;
    }
    public boolean isAssignmentWeightValid() {
        double total = 0;
        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }
        return Math.abs(total - 100.0) < 0.000001;
    }

    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight();
                }
            }
            // Round once, after adding all the weighted scores.
            averages[i] = (int) Math.round(total / 100.0);
        }
        return averages;
    }

    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();
        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    public void displayScores() {
        System.out.printf("Course: %s(%s)%n", courseName, courseId);
        System.out.printf("%-20s", "Student");
        for (Assignment assignment : assignments) {
            System.out.printf(" %14s", assignment.getAssignmentName());
        }
        System.out.printf(" %14s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                System.out.printf(" %14s", score == null ? "-" : score);
            }
            Integer finalScore = finalScores.get(i);
            System.out.printf(" %14s%n", finalScore == null ? "-" : finalScore);
        }

        System.out.printf("%-20s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf(" %14d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    public String toSimplifiedString() {
        return courseId + ", " + courseName + ", " + credits
                + ", " + department.getDepartmentName();
    }
    @Override
    public String toString() {
        String result = toSimplifiedString() + "\nAssignments: " + assignments
                + "\nStudents:";

        for (Student student : registeredStudents) {
            result += "\n" + student.toSimplifiedString();
        }
        return result + "\nValid weights: " + isAssignmentWeightValid();
    }
}
