package edu.course.lab06;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BoxTest {
    //Box со строчками
    @Test
    void BoxStoresAndReplacesValue() {//Box со строкой сохраняет и перезаписывает значение
        Box<String> box = new Box<>("привет");
        assertEquals("привет", box.get());

        box.set("hello");
        assertEquals("hello", box.get());
    }

    @Test
    void BoxWithoutCast() {//Box со строкой возвращает String без приведения типов
        Box<String> box = new Box<>("abc");
        String text = box.get(); // приведение типа не нужно
        assertEquals(3, text.length());
    }
    //Box с чиселками
    @Test
    void BoxSandRValues() {//Box с числом сохраняет и перезаписывает значение
        Box<Integer> box = new Box<>(10);
        int first = box.get();
        assertEquals(10, first);

        box.set(20);
        int second = box.get();
        assertEquals(20, second);
    }

    @Test
    void BoxValuesInMath() {//число из Box можно использовать в арифметике без приведения типов
        Box<Integer> box = new Box<>(41);
        int result = box.get() + 1;
        assertEquals(42, result);
    }
}
