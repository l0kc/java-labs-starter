package edu.course.lab04;

import java.util.Objects;


public final class ProjectTask {

    private final String title;
    private final int estTime;

    public ProjectTask(String title, int estTime) {
        Objects.requireNonNull(title, "title");
        if (title.isBlank()) {
            throw new IllegalArgumentException("Название задачи не может быть пустым");
        }
        if (estTime < 0) {
            throw new IllegalArgumentException("Трудоёмкость не может быть отрицательной: " + estTime);
        }
        this.title = title;
        this.estTime = estTime;
    }

    public String getTitle() {
        return title;
    }

    public int getEstTime() {
        return estTime;
    }

    @Override
    public String toString() {
        return "ProjectTask{title=" + title + ", effort=" + estTime + "}";
    }
}
