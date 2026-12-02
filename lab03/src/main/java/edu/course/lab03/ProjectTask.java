package edu.course.lab03;

public class ProjectTask {
    private final String task_name;
    private final TaskStatus Status;
    final int id;
    final int estTime;
    ProjectTask(TaskStatus Status, int id, int estTime, String task_name){
        this.Status = Status;
        this.estTime = estTime;
        this.id = id;
        this.task_name = task_name;
    }
    public TaskStatus getStatus() {
        return Status;
    }

    public int getId() {
        return id;
    }

    public int getEstTime() {
        return estTime;
    }

    public String getTask_name() {
        return task_name;
    }
}
