package edu.course.lab06;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

 // Учебный стек на основе ArrayList. врехний эл-нт стека - последний элемент списка,
 // поэтому все операции не сдвигают остальные элементы.
public final class Stack<T> {

    private final List<T> items = new ArrayList<>();
     //
    public void push(T value) {
        Objects.requireNonNull(value, "value");
        items.add(value);
    }
    // удаляет и возвращает верхний элемент.
    public T pop() {
        requireNotEmpty();
        return items.remove(items.size() - 1);
    }
     // Возвращает верхний элемент, не удаляя его.
    public T peek() {
        requireNotEmpty();
        return items.get(items.size() - 1);
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    private void requireNotEmpty() {
        if (items.isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
    }
}
