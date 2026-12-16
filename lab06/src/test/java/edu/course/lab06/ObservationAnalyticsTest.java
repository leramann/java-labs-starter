package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ObservationAnalyticsTest {

    private final ObservationAnalytics analytics = new ObservationAnalytics();

    private List<Observation> createObservations() {
        List<Observation> observations = new ArrayList<>();

        observations.add(new Observation("OBS-03", "processed", "Camera", 15));
        observations.add(new Observation("OBS-01", "new", "Sensor", 8));
        observations.add(new Observation("OBS-02", "processed", "Camera", 8));
        observations.add(new Observation("OBS-04", "new", "Radar", 20));

        return observations;
    }

    @Test
    void shouldCountObservationsByStatus() {
        List<Observation> observations = createObservations();

        Map<String, Integer> result = analytics.countByStatus(observations);

        assertEquals(2, result.get("new"));
        assertEquals(2, result.get("processed"));
        assertEquals(2, result.size());
    }

    @Test
    void shouldReturnUniqueSources() {
        List<Observation> observations = createObservations();

        Set<String> result = analytics.uniqueSources(observations);

        assertEquals(Set.of("Camera", "Sensor", "Radar"), result);
        assertEquals(3, result.size());
    }

    @Test
    void shouldSortByFeatureCountAndId() {
        List<Observation> observations = createObservations();

        List<Observation> result =
                analytics.sortByFeatureCountAndId(observations);

        assertEquals("OBS-01", result.get(0).getId());
        assertEquals("OBS-02", result.get(1).getId());
        assertEquals("OBS-03", result.get(2).getId());
        assertEquals("OBS-04", result.get(3).getId());
    }

    @Test
    void shouldNotChangeOriginalListWhenSorting() {
        List<Observation> observations = createObservations();

        List<String> originalOrder = observations.stream()
                .map(Observation::getId)
                .toList();

        List<Observation> sorted =
                analytics.sortByFeatureCountAndId(observations);

        List<String> orderAfterSorting = observations.stream()
                .map(Observation::getId)
                .toList();

        assertNotSame(observations, sorted);
        assertEquals(originalOrder, orderAfterSorting);
    }
}