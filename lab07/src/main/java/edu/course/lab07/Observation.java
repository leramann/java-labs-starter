package edu.course.lab07;

public class Observation {

    private final int id;
    private final String status;
    private final String source;
    private final String label;
    private final int featureCount;

    public Observation(int id, String status, String source,
                       String label, int featureCount) {
        this.id = id;
        this.status = status;
        this.source = source;
        this.label = label;
        this.featureCount = featureCount;
    }

    public int getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getSource() {
        return source;
    }

    public String getLabel() {
        return label;
    }

    public int getFeatureCount() {
        return featureCount;
    }
}