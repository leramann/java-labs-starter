package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class StringStreamProcessor {

    public static List<String> normalizeAndSort(List<String> strings) {
        return strings.stream()
                .filter(string -> !string.isBlank())
                .map(string -> string.toUpperCase(Locale.ROOT))
                .sorted(
                        Comparator.comparingInt(String::length)
                                .thenComparing(Comparator.naturalOrder())
                )
                .toList();
    }
}