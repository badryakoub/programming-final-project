package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AssignmentTest {
    @Test
    void assignmentIdsIncrease() {
        Assignment first = new Assignment("Lab", 40);
        Assignment second = new Assignment("Exam", 60);

        int firstNumber = Integer.parseInt(
                first.getAssignmentId().substring(1));

        assertEquals(String.format("A%02d", firstNumber + 1),
                second.getAssignmentId());
    }
    @Test
    void averageKeepsDecimals() {
        Assignment lab = new Assignment("Lab", 20);

        lab.getScores().add(80);
        lab.getScores().add(91);

        assertEquals(85.5, lab.calcAssignmentAvg());
    }
    @Test
    void averageCountsZeroAndSkipsMissingScores() {
        Assignment lab = new Assignment("Lab", 20);

        lab.getScores().add(0);
        lab.getScores().add(null);
        lab.getScores().add(90);

        assertEquals(45.0, lab.calcAssignmentAvg());
    }
    @Test
    void noRecordedScoresReturnsZero() {
        Assignment lab = new Assignment("Lab", 20);

        assertEquals(0.0, lab.calcAssignmentAvg());

        lab.getScores().add(null);

        assertEquals(0.0, lab.calcAssignmentAvg());
    }
}