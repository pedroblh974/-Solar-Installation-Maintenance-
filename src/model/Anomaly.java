package model;

public class Anomaly implements Identifiable {

    public static final String status_active = "active";
    public static final String status_closed = "closed";
    private final String id;
    private final Equipment equipment;
    private final Reading reading;
    private final Threshold threshold;
    private String description;
    private String severity;
    private String detectionDate;
    private String closureDate;
    private String status;

    public Anomaly(String id, Equipment equipment, Reading reading,
            Threshold threshold, String description, String severity,
            String detectionDate, String closureDate, String status) {

        if (id.isEmpty() || (equipment.getId()).isEmpty()) {
            throw new IllegalArgumentException("Anomaly must have an id and an equipment id");
        }

        if ((reading.getId()).isEmpty()) {
            throw new IllegalArgumentException("Anomaly must reference a reading");
        }

        if ((threshold.getId()).isEmpty()) {
            throw new IllegalArgumentException("Anomaly must reference a threshold");
        }

        if (!status_active.equals(status) && !status_closed.equals(status)) {
            throw new IllegalArgumentException("Invalid anomaly status: " + status);
        }

        if (status_active.equals(status) && closureDate != null) {
            throw new IllegalArgumentException("Active anomaly cannot have a closure date");
        }

        if (status_closed.equals(status) && closureDate.isEmpty()) {
            throw new IllegalArgumentException("Closed anomaly must have a closure date");
        }

        this.id = id;
        this.equipment = equipment;
        this.reading = reading;
        this.threshold = threshold;
        this.description = description;
        this.severity = severity;
        this.detectionDate = detectionDate;
        this.closureDate = closureDate;
        this.status = status;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getEquipmentId() {
        return equipment.getId();
    }

    public String getReadingId() {
        return reading.getId();
    }

    public Reading getReading() {
        return reading;
    }

    public String getThresholdId() {
        return threshold.getId();
    }

    public String getDescription() {
        return description;
    }

    public String getSeverity() {
        return severity;
    }

    public String getDetectionDate() {
        return detectionDate;
    }

    public String getClosureDate() {
        return closureDate;
    }

    public void setClosureDate(String date) {
        this.closureDate = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isActive() {
        return status_active.equals(status);
    }

    public boolean isSameProblem(Equipment equipment, Threshold threshold) {
        return ((this.getEquipmentId()).equals(equipment.getId())) && ((this.getThresholdId()).equals(threshold.getId()));
    }

    public void close(String closureDate) {
        if (!isActive()) {
            throw new IllegalStateException("Anomaly " + id + " is already closed");
        }
        if (closureDate.isEmpty()) {
            throw new IllegalArgumentException("Closure date is required");
        }
        this.closureDate = closureDate;
        this.status = status_closed;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Anomaly)) {
            return false;
        }
        return id.equals(((Anomaly) other).id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Anomaly " + id + "{\n  equipmentId = " + getEquipmentId() + "\n  severity = " + severity + "\n  status = " + status + "\n  detection date = " + detectionDate + "\n  closure date = " + closureDate + "\n  description = " + description + "\n}";
    }

}
