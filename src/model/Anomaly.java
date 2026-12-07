package model;

import exception.AnomalyAlreadyClosedException;
import exception.ClosureNotAllowedException;

public class Anomaly implements Identifiable {

    public static final String status_active = "active";
    public static final String status_closed = "closed";
    private final String id;
    private final String equipmentId;
    private final String readingId;
    private final String thresholdId;
    private String description;
    private String severity;
    private String detectionDate;
    private String closureDate;
    private String status;

    public Anomaly(String id, String equipmentId, String readingId, String thresholdId, String description, String severity,
            String detectionDate, String closureDate, String status) {

        if (id == null || id.isEmpty() || equipmentId == null || equipmentId.isEmpty()) {
            throw new IllegalArgumentException("Anomaly must have an id and an equipment id");
        }

        if (readingId == null || readingId.isEmpty()) {
            throw new IllegalArgumentException("Anomaly must reference a reading");
        }

        if (thresholdId == null || thresholdId.isEmpty()) {
            throw new IllegalArgumentException("Anomaly must reference a threshold");
        }

        if (!status_active.equals(status) && !status_closed.equals(status)) {
            throw new IllegalArgumentException("Invalid anomaly status: " + status);
        }

        if (status_active.equals(status) && closureDate != null) {
            throw new IllegalArgumentException("Active anomaly cannot have a closure date");
        }

        if (status_closed.equals(status) && (closureDate == null || closureDate.isEmpty())) {
            throw new IllegalArgumentException("Closed anomaly must have a closure date");
        }

        this.id = id;
        this.equipmentId = equipmentId;
        this.readingId = readingId;
        this.thresholdId = thresholdId;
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
        return equipmentId;
    }

    public String getReadingId() {
        return readingId;
    }

    public String getThresholdId() {
        return thresholdId;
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

    public boolean isSameProblem(String equipmentId, String thresholdId) {
        return ((this.getEquipmentId()).equals(equipmentId)) && ((this.getThresholdId()).equals(thresholdId));
    }

    public void close(String closureDate) {
        if (!isActive()) {
            throw new AnomalyAlreadyClosedException("Anomaly " + id + " is already closed");
        }
        if (closureDate == null || closureDate.isEmpty()) {
            throw new ClosureNotAllowedException("Closure date is required");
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