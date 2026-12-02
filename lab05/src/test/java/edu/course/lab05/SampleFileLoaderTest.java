package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SampleFileLoaderTest {

    @TempDir
    Path tempDir;

    private final SampleFileLoader loader = new SampleFileLoader();

    private Path createFile(String... lines) throws IOException {
        Path file = tempDir.resolve("profiles.txt");
        Files.write(
                file,
                List.of(lines),
                StandardCharsets.UTF_8
        );
        return file;
    }

    private String header() {
        return "id;label;source;featureCount;status";
    }

    @Test
    void shouldLoadCorrectFile() throws IOException {
        Path file = createFile(
                header(),
                "S-101;cat;camera-1;128;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getProfiles().size());
        assertEquals(0, result.getErrors().size());
        assertEquals("S-101", result.getProfiles().get(0).getId());
    }

    @Test
    void shouldReadUnicodeText() throws IOException {
        Path file = createFile(
                header(),
                "S-101;кошка;камера-1;128;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals("кошка", result.getProfiles().get(0).getLabel());
        assertEquals("камера-1", result.getProfiles().get(0).getSource());
    }

    @Test
    void shouldReportEmptyField() throws IOException {
        Path file = createFile(
                header(),
                "S-101;;camera-1;128;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals(0, result.getProfiles().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("label", result.getErrors().get(0).getField());
    }

    @Test
    void shouldReportInvalidNumber() throws IOException {
        Path file = createFile(
                header(),
                "S-101;cat;camera-1;bad;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("featureCount", result.getErrors().get(0).getField());
    }

    @Test
    void shouldReportUnknownStatus() throws IOException {
        Path file = createFile(
                header(),
                "S-101;cat;camera-1;128;UNKNOWN"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("status", result.getErrors().get(0).getField());
    }

    @Test
    void shouldReportWrongNumberOfColumns() throws IOException {
        Path file = createFile(
                header(),
                "S-101;cat;camera-1;128"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("row", result.getErrors().get(0).getField());
    }

    @Test
    void shouldLoadValidRowsAndReportInvalidRows() throws IOException {
        Path file = createFile(
                header(),
                "S-101;cat;camera-1;128;READY",
                "S-102;dog;camera-2;bad;READY",
                "S-103;bird;camera-3;64;FAILED"
        );

        LoadResult result = loader.load(file);

        assertEquals(2, result.getProfiles().size());
        assertEquals(1, result.getErrors().size());
        assertEquals(3, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void shouldThrowDataLoadingExceptionWhenFileDoesNotExist() {
        Path file = tempDir.resolve("missing.txt");

        DataLoadingException exception = assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );

        assertNotNull(exception.getCause());
        assertInstanceOf(IOException.class, exception.getCause());
    }
}