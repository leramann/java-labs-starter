package edu.course.lab05;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LoadResult {

    private final List<Profile> profiles;
    private final List<ValidationError> errors;

    public LoadResult(List<Profile> profiles, List<ValidationError> errors) {
        this.profiles = Collections.unmodifiableList(
                new ArrayList<>(profiles)
        );

        this.errors = Collections.unmodifiableList(
                new ArrayList<>(errors)
        );
    }

    public List<Profile> getProfiles() {
        return profiles;
    }

    public List<ValidationError> getErrors() {
        return errors;
    }
}