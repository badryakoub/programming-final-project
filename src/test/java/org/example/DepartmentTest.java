package org.example;

import org.junit.jupiter.api.Test;
import util.Util;
import static org.junit.jupiter.api.Assertions.*;

class DepartmentTest {
    @Test
    void convertsEachWordToTitleCase() {
        assertEquals("Computer Science And Math",
                Util.toTitleCase("computer SCIENCE and mATH"));
        assertEquals("Science", Util.toTitleCase("  SCIENCE  "));
        assertEquals("", Util.toTitleCase(""));
        assertNull(Util.toTitleCase(null));
    }
    @Test
    void checksDepartmentNames() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
        assertFalse(Department.isDepartmentNameValid("Math 2"));
        assertFalse(Department.isDepartmentNameValid("Fine-Arts"));
        assertFalse(Department.isDepartmentNameValid("   "));
        assertFalse(Department.isDepartmentNameValid(null));
    }
    @Test
    void onlyValidDepartmentsReceiveAnId() {
        int next = Department.getNextId();

        Department invalid = new Department("Science 2");
        assertNull(invalid.getDepartmentId());
        assertNull(invalid.getDepartmentName());
        assertEquals(next, Department.getNextId());

        Department first = new Department("computer SCIENCE");
        Department second = new Department("math");

        assertEquals(String.format("D%02d", next), first.getDepartmentId());
        assertEquals(String.format("D%02d", next + 1), second.getDepartmentId());
        assertEquals("Computer Science", first.getDepartmentName());
    }
    @Test
    void setterAcceptsOnlyValidNames() {
        Department department = new Department("math");

        department.setDepartmentName("fine ARTS");
        assertEquals("Fine Arts", department.getDepartmentName());

        department.setDepartmentName("Arts!");
        assertEquals("Fine Arts", department.getDepartmentName());
    }
}