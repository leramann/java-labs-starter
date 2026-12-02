package edu.course.lab05;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class SampleFileLoader {

    private static final String EXPECTED_HEADER =
            "id;label;source;featureCount;status";

    public LoadResult load(Path path) {
        List<Profile> profiles = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String header = reader.readLine();

            if (!EXPECTED_HEADER.equals(header)) {
                throw new DataLoadingException(
                        "Invalid file header",
                        new IllegalArgumentException("Unexpected header")
                );
            }

            String line;
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                Profile profile = parseLine(line, lineNumber, errors);

                if (profile != null) {
                    profiles.add(profile);
                }
            }

        } catch (IOException e) {
            throw new DataLoadingException(
                    "Cannot read " + path, e
            );
        }

        return new LoadResult(profiles, errors);
    }

    private Profile parseLine(
            String line,
            int lineNumber,
            List<ValidationError> errors) {

        String[] fields = line.split(";", -1);

        if (fields.length != 5) {
            errors.add(new ValidationError(
                    lineNumber,
                    "row",
                    "Expected 5 fields"
            ));
            return null;
        }

        String id = fields[0].trim();
        String label = fields[1].trim();
        String source = fields[2].trim();
        String featureCountText = fields[3].trim();
        String statusText = fields[4].trim();

        if (id.isEmpty()) {
            errors.add(new ValidationError(
                    lineNumber, "id", "Field is empty"
            ));
            return null;
        }

        if (label.isEmpty()) {
            errors.add(new ValidationError(
                    lineNumber, "label", "Field is empty"
            ));
            return null;
        }

        if (source.isEmpty()) {
            errors.add(new ValidationError(
                    lineNumber, "source", "Field is empty"
            ));
            return null;
        }

        if (featureCountText.isEmpty()) {
            errors.add(new ValidationError(
                    lineNumber, "featureCount", "Field is empty"
            ));
            return null;
        }

        int featureCount;

        try {
            featureCount = Integer.parseInt(featureCountText);
        } catch (NumberFormatException e) {
            errors.add(new ValidationError(
                    lineNumber,
                    "featureCount",
                    "Invalid number"
            ));
            return null;
        }

        if (featureCount < 0) {
            errors.add(new ValidationError(
                    lineNumber,
                    "featureCount",
                    "Number cannot be negative"
            ));
            return null;
        }

        if (statusText.isEmpty()) {
            errors.add(new ValidationError(
                    lineNumber, "status", "Field is empty"
            ));
            return null;
        }

        Status status;

        try {
            status = Status.valueOf(statusText);
        } catch (IllegalArgumentException e) {
            errors.add(new ValidationError(
                    lineNumber,
                    "status",
                    "Unknown status"
            ));
            return null;
        }

        return new Profile(
            id, label, source, featureCount, status
        );
    }
}