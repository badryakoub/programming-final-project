package org.example;

public class Main {
    public static void main(String[] args) {
        Department department = new Department("computer science");
        Address address = new Address(10, "Main", "Montreal", Province.QC, "H2X1Y4");
        Course course = new Course("programming 1", 2.5, department);

        course.addAssignment("Assignment01", 10);
        course.addAssignment("Assignment02", 15);
        course.addAssignment("Assignment03", 15);
        course.addAssignment("Exam01", 25);
        course.addAssignment("Exam02", 35);

        Student ethan = new Student("ethan collins", Gender.MALE, address, department);
        Student lucas = new Student("lucas bennett", Gender.MALE, address, department);
        Student ava = new Student("ava harrington", Gender.FEMALE, address, department);

        ethan.registerCourse(course);
        lucas.registerCourse(course);
        course.registerStudent(ava);

        if (course.isAssignmentWeightValid()) {
            course.generateScores();
            course.displayScores();
        } else {
            System.out.println("Assignment weights must add up to 100%.");
        }
    }
}
