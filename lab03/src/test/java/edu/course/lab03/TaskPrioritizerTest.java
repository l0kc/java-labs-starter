package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TaskPrioritizerTest {

    final ProjectTask bigDone = new ProjectTask(TaskStatus.DONE, 8, 10, "ze biggest SoSuN");
    final ProjectTask smallBlocked = new ProjectTask(TaskStatus.BLOCKED, 3, 10, "ze smallest SoSuN");
    TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy(), new StatusPriorityPolicy());
    @Test
    void choosesTaskWithGreaterEffort() {
        assertEquals(bigDone.getTask_name(), prioritizer.choice());
    }

    @Test
    void choosesTaskWithHigherStatusPriority() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy(), new StatusPriorityPolicy());
        assertEquals(smallBlocked.getStatus(), prioritizer.choice());
        assertSame(smallBlocked, prioritizer.choice());
    }

    @Test
    void policyCanBeReplacedWithoutChangingPrioritizer() {
    }

    @Test
    void tieReturnsFirstTask() {
        ProjectTask a = new ProjectTask(TaskStatus.TODO, 5, 10, "A");
        ProjectTask b = new ProjectTask( TaskStatus.TODO, 5, 10, "B");

        assertEquals(a, prioritizer.choice());
    }

    @Test
    void tasksAreNotModified() {
        prioritizer.choice();
        assertEquals(8, bigDone.getEstTime());
        assertEquals(TaskStatus.DONE, bigDone.getStatus());
        assertEquals(3, smallBlocked.getEstTime());
        assertEquals(TaskStatus.BLOCKED, smallBlocked.getStatus());
    }
}
