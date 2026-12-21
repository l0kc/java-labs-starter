package edu.course.lab08;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class BatchProcessorTest {

    private final BatchProcessor<Integer, Integer> processor = new BatchProcessor<>();
    private final ExecutorService executor = Executors.newFixedThreadPool(2);

    @AfterEach
    void shutdownExecutor() {
        executor.shutdown();
    }

    @Test
    void preparatoryTaskReturnsResultsInOrder() throws Exception {
        ExecutorService own = Executors.newFixedThreadPool(2);
        try {
            List<Callable<Integer>> tasks = List.of(() -> 10, () -> 20, () -> 30);
            List<Future<Integer>> futures = new ArrayList<>();
            for (Callable<Integer> task : tasks) {
                futures.add(own.submit(task));
            }
            List<Integer> results = new ArrayList<>();
            for (Future<Integer> future : futures) {
                results.add(future.get());
            }
            assertEquals(List.of(10, 20, 30), results);
        } finally {
            own.shutdown();
        }
    }

    @Test
    void emptyInputGivesEmptyResult() throws InterruptedException {
        assertTrue(processor.processSequentially(List.of(), x -> x).isEmpty());
        assertTrue(processor.processConcurrently(List.of(), x -> x, executor).isEmpty());
    }

    @Test
    void processesSeveralTasks() throws InterruptedException {
        var results = processor.processConcurrently(List.of(1, 2, 3), x -> x * 10, executor);

        assertEquals(List.of(10, 20, 30), results.stream().map(r -> r.value()).toList());
    }

    @Test
    void keepsInputOrderWhenFirstTaskFinishesLast() throws InterruptedException {
        CountDownLatch secondDone = new CountDownLatch(1);

        var results = processor.processConcurrently(List.of(1, 2), x -> {
            if (x == 1) {
                if (!secondDone.await(5, TimeUnit.SECONDS)) {
                    throw new IllegalStateException("timeout");
                }
            } else {
                secondDone.countDown();
            }
            return x * 10;
        }, executor);

        assertTrue(results.stream().allMatch(r -> r.isSuccess()));
        assertEquals(List.of(10, 20), results.stream().map(r -> r.value()).toList());
    }

    @Test
    void oneFailureDoesNotRemoveOtherResults() throws InterruptedException {
        TaskFunction<Integer, Integer> function = x -> {
            if (x == 2) {
                throw new IOException("bad input");
            }
            return x;
        };

        for (var results : List.of(
                processor.processSequentially(List.of(1, 2, 3), function),
                processor.processConcurrently(List.of(1, 2, 3), function, executor))) {
            assertEquals(3, results.size());
            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertEquals(1, results.get(1).index());
            assertEquals("bad input", results.get(1).error().getMessage());
            assertTrue(results.get(2).isSuccess());
        }
    }

    @Test
    void doesNotChangeInput() throws InterruptedException {
        List<Integer> inputs = new ArrayList<>(List.of(3, 1, 2));

        processor.processSequentially(inputs, x -> x);
        processor.processConcurrently(inputs, x -> x, executor);

        assertEquals(List.of(3, 1, 2), inputs);
    }

    @Test
    void ownerShutsDownExecutor() throws InterruptedException {
        ExecutorService own = Executors.newFixedThreadPool(2);
        try {
            processor.processConcurrently(List.of(1), x -> x, own);
            assertFalse(own.isShutdown()); // процессор чужой executor не закрывает
        } finally {
            own.shutdown();
        }
        assertTrue(own.awaitTermination(5, TimeUnit.SECONDS));
    }

    @Test
    void countsRecordsInFiles(@TempDir Path dir) throws Exception {
        Path good = Files.writeString(dir.resolve("good.txt"), "a\n\nb\n");
        Path missing = dir.resolve("missing.txt");

        var results = new BatchProcessor<Path, Long>().processConcurrently(
                List.of(good, missing),
                path -> {
                    // корректной записью считаем непустую строку
                    try (var lines = Files.lines(path)) {
                        return lines.filter(line -> !line.isBlank()).count();
                    }
                },
                executor);

        assertEquals(2L, results.get(0).value());
        assertFalse(results.get(1).isSuccess());
    }
}