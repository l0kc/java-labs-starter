package edu.course.lab08;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public final class BatchProcessor<T, R> {

    public List<TaskResult<R>> processSequentially(
            List<T> inputs,
            TaskFunction<T, R> function) {
        List<TaskResult<R>> results = new ArrayList<>();
        for (int i = 0; i < inputs.size(); i++) {
            try {
                results.add(TaskResult.success(i, function.apply(inputs.get(i))));
            } catch (InterruptedException e) {
                // в сигнатуре нет throws: восстанавливаем флаг и прекращаем обработку
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Обработка прервана", e);
            } catch (Exception e) {
                results.add(TaskResult.failure(i, e));
            }
        }
        return results;
    }

    public List<TaskResult<R>> processConcurrently(
            List<T> inputs,
            TaskFunction<T, R> function,
            ExecutorService executor) throws InterruptedException {
        List<Future<R>> futures = new ArrayList<>();
        try {
            // сначала отправляем все задачи, потом ждём: иначе не будет параллельности
            for (T input : inputs) {
                futures.add(executor.submit(() -> function.apply(input)));
            }
            // результаты собирает только вызывающий поток, поэтому гонки нет
            List<TaskResult<R>> results = new ArrayList<>();
            for (int i = 0; i < futures.size(); i++) {
                try {
                    results.add(TaskResult.success(i, futures.get(i).get()));
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof InterruptedException interrupted) {
                        throw interrupted;
                    }
                    if (cause instanceof Error error) {
                        throw error;
                    }
                    results.add(TaskResult.failure(i, (Exception) cause));
                }
            }
            return results;
        } finally {
            // на завершённые задачи cancel не влияет; executor закрывать нельзя
            futures.forEach(future -> future.cancel(true));
        }
    }
}