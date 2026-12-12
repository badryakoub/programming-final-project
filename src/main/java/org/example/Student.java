package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Student {
    @EqualsAndHashCode.Include
    private final String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private final List<Course> registeredCourses = new ArrayList<>();
    private static int nextId = 1;

    public Student(String studentName, Gender gender,
                   Address address, Department department) {
        studentId = String.format("S%06d", nextId++);
        setStudentName(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
    }
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    public boolean registerCourse(Course course) {
        return course != null && course.registerStudent(this);
    }

    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        int index = course.getRegisteredStudents().indexOf(this);
        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(index);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(index);
        }
        course.getFinalScores().remove(index);
        return true;
    }
    public String toSimplifiedString() {
        return studentId + ", " + studentName + ", " + department.getDepartmentName();
    }
    @Override
    public String toString() {
        String result = studentId + ", " + studentName + ", " + gender
                + ", " + address + ", " + department + "\nCourses:";

        for (Course course : registeredCourses) {
            result += "\n" + course.getCourseId() + ", " + course.getCourseName()
                    + ", " + course.getDepartment().getDepartmentName();
        }
        return result;
    }
}
