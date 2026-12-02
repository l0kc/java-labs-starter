package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EffortPriorityPolicyTest {

    PriorityPolicy policy = new EffortPriorityPolicy();

    @Test
    void priorityEqualsEffort() {
        ProjectTask task = new ProjectTask( TaskStatus.TODO, 8, 10, "Реализовать API");
        assertEquals(10, policy.calculatePriority(task));
    }

    @Test
    void greaterEffortGivesHigherPriority() {
        ProjectTask small = new ProjectTask(TaskStatus.TODO, 1, 1, "Правка");
        ProjectTask big = new ProjectTask(TaskStatus.TODO, 13,10, "Модуль");
        assertTrue(policy.calculatePriority(big) > policy.calculatePriority(small));
    }
}
