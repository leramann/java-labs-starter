package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StringStreamProcessorTest {

    @Test
    void shouldFilterNormalizeAndSortStringsWithoutChangingOriginalList() {
        List<String> strings = new ArrayList<>(
                List.of("java", "", "git", "maven", "api")
        );

        List<String> originalCopy = new ArrayList<>(strings);

        List<String> result = StringStreamProcessor.normalizeAndSort(strings);

        assertEquals(
                List.of("API", "GIT", "JAVA", "MAVEN"),
                result
        );

        assertEquals(originalCopy, strings);
    }

    @Test
    void shouldReturnEmptyListWhenInputIsEmpty() {
        List<String> result = StringStreamProcessor.normalizeAndSort(List.of());

        assertEquals(List.of(), result);
    }
}