package edu.course.lab03;

public class StatusPriorityPolicy implements  PriorityPolicy{

    @Override
    public int calculatePriority(ProjectTask task) {
        return switch (task.getStatus()) {
            case DONE -> 0;
            case TODO -> 2;
            case IN_PROGRESS -> 1;
            case BLOCKED -> 3;
        };
    }
}
