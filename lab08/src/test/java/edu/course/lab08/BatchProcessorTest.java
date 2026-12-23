package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    private final BatchProcessor<Integer, Integer> processor =
            new BatchProcessor<>();

    @Test
    void shouldReturnEmptyListForEmptyInput() {
        List<TaskResult<Integer>> results =
                processor.processSequentially(List.of(), value -> value * 2);

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldProcessAllItemsSequentially() {
        List<Integer> input = List.of(1, 2, 3);

        List<TaskResult<Integer>> results =
                processor.processSequentially(input, value -> value * 2);

        assertEquals(3, results.size());
        assertEquals(2, results.get(0).value());
        assertEquals(4, results.get(1).value());
        assertEquals(6, results.get(2).value());
    }

    @Test
    void shouldKeepSuccessfulResultsWhenOneTaskFails() {
        List<Integer> input = List.of(1, 2, 3);

        List<TaskResult<Integer>> results =
                processor.processSequentially(input, value -> {
                    if (value == 2) {
                        throw new Exception("Invalid value");
                    }
                    return value * 10;
                });

        assertTrue(results.get(0).isSuccess());
        assertFalse(results.get(1).isSuccess());
        assertTrue(results.get(2).isSuccess());

        assertEquals(10, results.get(0).value());
        assertEquals("Invalid value", results.get(1).error().getMessage());
        assertEquals(30, results.get(2).value());
    }

    @Test
    void shouldNotChangeInputList() {
        List<Integer> input = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> original = new ArrayList<>(input);

        processor.processSequentially(input, value -> value * 2);

        assertEquals(original, input);
    }

    @Test
    void shouldPreserveInputOrderWhenTasksFinishAtDifferentTimes()
            throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            CountDownLatch otherTasksFinished = new CountDownLatch(2);

            List<Integer> input = List.of(1, 2, 3);

            List<TaskResult<Integer>> results =
                    processor.processConcurrently(input, value -> {

                        if (value == 1) {
                            if (!otherTasksFinished.await(5, TimeUnit.SECONDS)) {
                                throw new IllegalStateException("Timeout");
                            }
                        } else {
                            otherTasksFinished.countDown();
                        }

                        return value * 10;
                    }, executor);

            assertEquals(List.of(10, 20, 30),
                    results.stream().map(TaskResult::value).toList());

        } finally {
            executor.shutdown();
        }

        assertTrue(executor.isShutdown());
    }

    @Test
    void shouldKeepSuccessfulResultsWhenConcurrentTaskFails()
            throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            List<TaskResult<Integer>> results =
                    processor.processConcurrently(
                            List.of(1, 2, 3),
                            value -> {
                                if (value == 2) {
                                    throw new Exception("Task failed");
                                }
                                return value * 10;
                            },
                            executor
                    );

            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertTrue(results.get(2).isSuccess());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void shouldNotShutdownExecutorOwnedByCaller()
            throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            processor.processConcurrently(
                    List.of(1, 2, 3),
                    value -> value * 2,
                    executor
            );

            assertFalse(executor.isShutdown());

        } finally {
            executor.shutdown();
        }

        assertTrue(executor.isShutdown());
    }
}