package edu.course.lab05;

public final class Profile {

    private final String id;
    private final String label;
    private final String source;
    private final int featureCount;
    private final Status status;

    public Profile(String id, String label, String source,
                   int featureCount, Status status) {
        this.id = id;
        this.label = label;
        this.source = source;
        this.featureCount = featureCount;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public int getFeatureCount() {
        return featureCount;
    }

    public Status getStatus() {
        return status;
    }
}