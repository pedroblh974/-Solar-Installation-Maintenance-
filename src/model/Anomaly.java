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
    private final String description;
    private final String detectionDate;
    private String closureDate;
    private String status;

    // Creates a new Anomaly object.
    public Anomaly(String id, String equipmentId, String readingId, String thresholdId, String description,
            String detectionDate) {
        this.id = DomainValidation.requireText(id, "Id");
        this.equipmentId = DomainValidation.requireText(equipmentId, "equipment Id");
        this.readingId = DomainValidation.requireText(readingId, "reading Id");
        this.thresholdId = DomainValidation.requireText(thresholdId, "threshold Id");
        this.description = DomainValidation.requireText(description, "description");
        this.detectionDate = DomainValidation.requireDate(detectionDate, "detection date");
        this.status = status_active;
    }

    @Override
    // Gets the values stored in this object.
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

    public String getDetectionDate() {
        return detectionDate;
    }

    public String getClosureDate() {
        return closureDate;
    }

    // Sets the values stored in this object.
    public void setClosureDate(String date) {
        this.closureDate = DomainValidation.requireDate(date, "closure date");
    }

    public String getStatus() {
        return status;

    }

    public void setStatus(String status) {
        if (!status_active.equals(status) && !status_closed.equals(status)) {
            // Handles illegal argument exception.
            throw new IllegalArgumentException("Invalid anomaly status: " + status);
        }
        this.status = status;
    }

    public boolean isActive() {
        return status_active.equals(status);
    }

    public boolean isSameProblem(String equipmentId, String thresholdId) {
        return ((this.getEquipmentId()).equals(equipmentId)) && ((this.getThresholdId()).equals(thresholdId));
    }

    // Closes this anomaly.
    public void close(String closureDate) {
        if (!isActive()) {
            // Handles anomaly already closed exception.
            throw new AnomalyAlreadyClosedException("Anomaly " + id + " is already closed");
        }
        if (closureDate == null || closureDate.isEmpty()) {
            // Handles closure not allowed exception.
            throw new ClosureNotAllowedException("Closure date is required");
        }
        this.closureDate = closureDate;
        this.status = status_closed;
    }

    @Override
    // Checks whether two objects are equal.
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
    // Returns the hash code of this object.
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    // Returns a text description of this object.
    public String toString() {
        return "Anomaly " + id + "{\n  equipmentId = " + getEquipmentId() + "\n  status = " + status
                + "\n  detection date = " + detectionDate + "\n  closure date = " + closureDate + "\n  description = "
                + description + "\n}";
    }

}
