package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DataAnalyticsTest {

    private final DataAnalytics analytics = new DataAnalytics();

    @Test
    void shouldFilterObservationsByStatus() {
        List<Observation> observations = List.of(
                new Observation(1, "ACTIVE", "Sensor A", "Network", 12),
                new Observation(2, "INACTIVE", "Sensor B", "Security", 8),
                new Observation(3, "ACTIVE", "Sensor C", "Network", 15)
        );

        List<Observation> result =
                analytics.filterByStatus(observations, "ACTIVE");

        assertEquals(2, result.size());
        assertEquals(1, result.get(0).getId());
        assertEquals(3, result.get(1).getId());
    }

    @Test
    void shouldReturnEmptyListWhenNoMatchingStatusExists() {
        List<Observation> observations = List.of(
                new Observation(1, "ACTIVE", "Sensor A", "Network", 12)
        );

        List<Observation> result =
                analytics.filterByStatus(observations, "INACTIVE");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyListForEmptyInput() {
        List<Observation> result =
                analytics.filterByStatus(List.of(), "ACTIVE");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnSortedNormalizedLabels() {
        List<Observation> observations = List.of(
                new Observation(1, "ACTIVE", "Sensor A", " network ", 12),
                new Observation(2, "ACTIVE", "Sensor B", "Security", 8),
                new Observation(3, "INACTIVE", "Sensor C", "network", 15)
        );

        List<String> result = analytics.getSortedLabels(observations);

        assertEquals(
                List.of("NETWORK", "NETWORK", "SECURITY"),
                result
        );
    }

    @Test
    void shouldCountObservationsByNormalizedLabel() {
        List<Observation> observations = List.of(
                new Observation(1, "ACTIVE", "Sensor A", "Network", 12),
                new Observation(2, "INACTIVE", "Sensor B", "Security", 8),
                new Observation(3, "ACTIVE", "Sensor C", " network ", 15)
        );

        Map<String, Long> result = analytics.countByLabel(observations);

        assertEquals(
                Map.of(
                        "NETWORK", 2L,
                        "SECURITY", 1L
                ),
                result
        );
    }

    @Test
    void shouldReturnEmptyMapWhenCountingEmptyInput() {
        Map<String, Long> result = analytics.countByLabel(List.of());

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldFindObservationWithMaximumFeatureCount() {
        List<Observation> observations = List.of(
                new Observation(1, "ACTIVE", "Sensor A", "Network", 12),
                new Observation(2, "INACTIVE", "Sensor B", "Security", 8),
                new Observation(3, "ACTIVE", "Sensor C", "Network", 25)
        );

        Optional<Observation> result =
                analytics.findObservationWithMaxFeatureCount(observations);

        assertTrue(result.isPresent());
        assertEquals(3, result.orElseThrow().getId());
        assertEquals(25, result.orElseThrow().getFeatureCount());
    }

    @Test
    void shouldReturnEmptyOptionalWhenFindingMaximumInEmptyList() {
        Optional<Observation> result =
                analytics.findObservationWithMaxFeatureCount(List.of());

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldSortByFeatureCountAndThenByIdWithoutChangingOriginalList() {
        List<Observation> observations = new ArrayList<>(List.of(
                new Observation(5, "ACTIVE", "Sensor A", "Network", 12),
                new Observation(2, "ACTIVE", "Sensor B", "Security", 8),
                new Observation(3, "INACTIVE", "Sensor C", "Network", 12),
                new Observation(1, "ACTIVE", "Sensor D", "Security", 8)
        ));

        List<Observation> originalCopy = new ArrayList<>(observations);

        List<Observation> result =
                analytics.sortByFeatureCountAndId(observations);

        assertEquals(
                List.of(1, 2, 3, 5),
                result.stream()
                        .map(Observation::getId)
                        .toList()
        );

        assertEquals(originalCopy, observations);
    }

    @Test
    void shouldCalculateAverageFeatureCountBySource() {
        List<Observation> observations = List.of(
                new Observation(1, "ACTIVE", "Sensor A", "Network", 10),
                new Observation(2, "ACTIVE", "Sensor A", "Security", 20),
                new Observation(3, "INACTIVE", "Sensor B", "Network", 8)
        );

        Map<String, Double> result =
                analytics.averageFeatureCountBySource(observations);

        assertEquals(15.0, result.get("Sensor A"), 0.001);
        assertEquals(8.0, result.get("Sensor B"), 0.001);
    }

    @Test
    void shouldReturnEmptyMapWhenCalculatingAverageForEmptyInput() {
        Map<String, Double> result =
                analytics.averageFeatureCountBySource(List.of());

        assertTrue(result.isEmpty());
    }
}