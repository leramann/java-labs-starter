package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ObservationAnalytics {

    // Подсчитываем количество наблюдений с каждым статусом
    public Map<String, Integer> countByStatus(List<Observation> observations) {
        Map<String, Integer> result = new HashMap<>();

        for (Observation observation : observations) {
            result.merge(observation.getStatus(), 1, Integer::sum);
        }

        return result;
    }

    // Получаем список уникальных источников
    public Set<String> uniqueSources(List<Observation> observations) {
        Set<String> result = new HashSet<>();

        for (Observation observation : observations) {
            result.add(observation.getSource());
        }

        return result;
    }

    // Сортируем наблюдения по количеству признаков и идентификатору
    public List<Observation> sortByFeatureCountAndId(List<Observation> observations) {
        List<Observation> result = new ArrayList<>(observations);

        result.sort(
                Comparator.comparingInt(Observation::getFeatureCount)
                        .thenComparing(Observation::getId)
        );

        return result;
    }
}