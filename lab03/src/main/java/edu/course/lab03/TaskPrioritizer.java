package edu.course.lab03;

public class TaskPrioritizer {
    private final PriorityPolicy priorityPolicy1;
    private final PriorityPolicy priorityPolicy2;
    ProjectTask task1;
    ProjectTask task2;
    TaskPrioritizer(PriorityPolicy priorityPolicy1,PriorityPolicy priorityPolicy2){
        this.priorityPolicy1 = priorityPolicy1;
        this.priorityPolicy2= priorityPolicy2;
    }
    public String choice(){
        if (priorityPolicy1.calculatePriority(task1) < priorityPolicy2.calculatePriority(task2)){
            return task2.getTask_name();
        }
        else{return task1.getTask_name();}
    }
}
