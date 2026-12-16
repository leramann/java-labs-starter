package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {

    public List<Observation> filterByStatus(
            List<Observation> observations,
            String status
    ) {
        return observations.stream()
                .filter(observation ->
                        observation.getStatus().equals(status)
                )
                .toList();
    }

    public List<String> getSortedLabels(List<Observation> observations) {
        return observations.stream()
                .map(observation ->
                        observation.getLabel().trim().toUpperCase(Locale.ROOT)
                )
                .sorted()
                .toList();
    }

    public Map<String, Long> countByLabel(
            List<Observation> observations
    ) {
        return observations.stream()
                .collect(Collectors.groupingBy(
                        observation ->
                                observation.getLabel()
                                        .trim()
                                        .toUpperCase(Locale.ROOT),
                        Collectors.counting()
                ));
    }

    public Optional<Observation> findObservationWithMaxFeatureCount(
            List<Observation> observations
    ) {
        return observations.stream()
                .max(Comparator.comparingInt(Observation::getFeatureCount));
    }

    public List<Observation> sortByFeatureCountAndId(
            List<Observation> observations
    ) {
        return observations.stream()
                .sorted(
                        Comparator.comparingInt(Observation::getFeatureCount)
                                .thenComparingInt(Observation::getId)
                )
                .toList();
    }

    public Map<String, Double> averageFeatureCountBySource(
            List<Observation> observations
    ) {
        return observations.stream()
                .collect(Collectors.groupingBy(
                        Observation::getSource,
                        Collectors.averagingInt(Observation::getFeatureCount)
                ));
    }
}