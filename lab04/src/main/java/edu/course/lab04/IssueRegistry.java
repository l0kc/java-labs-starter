package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

//реестр задач, содержащий не наследуемый HashMap
// Null в роли ключа или значения не допускается.
public class IssueRegistry {

    private final Map<IssueId, ProjectTask> tasks = new HashMap<>();

    public ProjectTask put(IssueId id, ProjectTask task) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(task, "task");
        return tasks.put(id, task);
    }
    //возврщает добавленную задачу или заменённую существующую с равным ключом
    //может вернуть null, если поле задачи было пустым

    public ProjectTask get(IssueId id) {
        Objects.requireNonNull(id, "id");
        return tasks.get(id);
    }
    //возвращает id задачи или null, если ключа

    public ProjectTask remove(IssueId id) {
        Objects.requireNonNull(id, "id");
        return tasks.remove(id);
    }
    //возвращает удалённую задачу или null,если такого id не было
    public boolean containsKey(IssueId id) {
        Objects.requireNonNull(id, "id");
        return tasks.containsKey(id);
    }
    // проверяет существование id задачи
    public int size() {
        return tasks.size();
    }
}
