package edu.course.lab04;

import java.util.Objects;


public final class ProjectTask {

    private final String title;
    private final int estTime;

    public ProjectTask(String title, int estTime) {
        Objects.requireNonNull(title);
        if (title.isBlank()) {
            throw new IllegalArgumentException("Назови задачу");
        }
        if (estTime < 0) {
            throw new IllegalArgumentException("Вчера работаем?");
        }
        this.title = title;
        this.estTime = estTime;
    }
    @Override
    public String toString() {
        return "ProjectTask{title=" + title + ", effort=" + estTime + "}";
    }
}
