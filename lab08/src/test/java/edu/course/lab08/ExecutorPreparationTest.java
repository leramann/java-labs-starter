package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExecutorPreparationTest {

    @Test
    void shouldExecuteThreeCallableTasks() throws Exception {
        Callable<Integer> task1 = () -> 10;
        Callable<Integer> task2 = () -> 20;
        Callable<Integer> task3 = () -> 30;

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<Future<Integer>> futures = new ArrayList<>();

            futures.add(executor.submit(task1));
            futures.add(executor.submit(task2));
            futures.add(executor.submit(task3));

            List<Integer> results = new ArrayList<>();

            for (Future<Integer> future : futures) {
                results.add(future.get());
            }

            assertEquals(List.of(10, 20, 30), results);

        } finally {
            executor.shutdown();
        }

        assertTrue(executor.isShutdown());
    }
}