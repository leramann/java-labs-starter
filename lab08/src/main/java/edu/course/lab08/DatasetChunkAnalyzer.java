package edu.course.lab08;

import java.util.List;
import java.util.concurrent.ExecutorService;

/**
 * Анализирует независимые части числового набора данных.
 */
public final class DatasetChunkAnalyzer {

    private final BatchProcessor<double[], ChunkStatistics> processor =
            new BatchProcessor<>();

    public List<TaskResult<ChunkStatistics>> analyze(
            List<double[]> chunks,
            ExecutorService executor) throws InterruptedException {

        return processor.processConcurrently(
                chunks,
                chunk -> {
                    if (chunk == null || chunk.length == 0) {
                        throw new IllegalArgumentException(
                                "Chunk must not be empty"
                        );
                    }

                    double sum = 0;

                    for (double number : chunk) {
                        if (!Double.isFinite(number)) {
                            throw new IllegalArgumentException(
                                    "Chunk contains an invalid number"
                            );
                        }
                        sum += number;
                    }

                    double average = sum / chunk.length;

                    return new ChunkStatistics(sum, average);
                },
                executor
        );
    }

    public record ChunkStatistics(double sum, double average) {
    }
}