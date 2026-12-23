package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class DatasetChunkAnalyzerTest {

    private final DatasetChunkAnalyzer analyzer =
            new DatasetChunkAnalyzer();

    @Test
    void shouldCalculateSumAndAverage() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<DatasetChunkAnalyzer.ChunkStatistics>> results =
                    analyzer.analyze(
                            List.of(
                                    new double[]{1, 2, 3},
                                    new double[]{4, 6}
                            ),
                            executor
                    );

            assertTrue(results.get(0).isSuccess());
            assertEquals(6.0, results.get(0).value().sum());
            assertEquals(2.0, results.get(0).value().average());

            assertTrue(results.get(1).isSuccess());
            assertEquals(10.0, results.get(1).value().sum());
            assertEquals(5.0, results.get(1).value().average());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void shouldReturnErrorForEmptyChunk() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<DatasetChunkAnalyzer.ChunkStatistics>> results =
                    analyzer.analyze(
                            List.of(
                                    new double[]{1, 2},
                                    new double[]{}
                            ),
                            executor
                    );

            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void shouldContinueProcessingAfterInvalidChunk()
            throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            List<TaskResult<DatasetChunkAnalyzer.ChunkStatistics>> results =
                    analyzer.analyze(
                            List.of(
                                    new double[]{2, 4},
                                    new double[]{Double.NaN},
                                    new double[]{6, 8}
                            ),
                            executor
                    );

            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertTrue(results.get(2).isSuccess());

            assertEquals(6.0, results.get(0).value().sum());
            assertEquals(14.0, results.get(2).value().sum());

        } finally {
            executor.shutdown();
        }
    }
}