package model;

import java.util.Objects;


public class Threshold implements Identifiable {

    private final String id;
    private final String equipmentId;
    private final Metric metric;
    private double minValue;
    private double maxValue;
    private String severity;
    private boolean active;

    public Threshold(String id, String equipmentId, Metric metric,
                     double minValue, double maxValue, String severity, boolean active) {
        this.id = DomainValidation.requireText(id, "Threshold id");
        this.equipmentId = requireEquipmentId(equipmentId);
        if (metric == null) {
            throw new IllegalArgumentException("Metric is required");
        }
        this.metric = metric;
        setRange(minValue, maxValue);
        this.severity = DomainValidation.requireText(severity, "Severity");
        this.active = active;
    }

   
    public Threshold(String id, String equipmentId, Metric metric,
                     double minValue, double maxValue, String severity) {
        this(id, equipmentId, metric, minValue, maxValue, severity, true);
    }

    
    public static Threshold of(String id, String equipmentId, Metric metric,
                               String minText, String maxText, String severity, boolean active) {
        double min = DomainValidation.requireNumber(minText, "Minimum value");
        double max = DomainValidation.requireNumber(maxText, "Maximum value");
        return new Threshold(id, equipmentId, metric, min, max, severity, active);
    }

    private static String requireEquipmentId(String equipmentId) {
        String value = DomainValidation.requireText(equipmentId, "Equipment id");
        if (!DomainValidation.isValidEquipmentId(value)) {
            throw new IllegalArgumentException("Invalid equipment id: " + value);
        }
        return value;
    }

    private void setRange(double min, double max) {
        double checkedMin = DomainValidation.requireInRange(
                min, -Double.MAX_VALUE, Double.MAX_VALUE, "Minimum value");
        double checkedMax = DomainValidation.requireInRange(
                max, -Double.MAX_VALUE, Double.MAX_VALUE, "Maximum value");
        if (checkedMin > checkedMax) {
            throw new IllegalArgumentException(
                    "Minimum value (" + checkedMin + ") must not exceed maximum value (" + checkedMax + ")");
        }
        this.minValue = checkedMin;
        this.maxValue = checkedMax;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public Metric getMetric() {
        return metric;
    }

    public Unit getUnit() {
        return metric.getUnit();
    }

    public double getMinValue() {
        return minValue;
    }

    public double getMaxValue() {
        return maxValue;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = DomainValidation.requireText(severity, "Severity");
    }

    public boolean isActive() {
        return active;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    public void update(double minValue, double maxValue) {
        setRange(minValue, maxValue);
    }

    
    public boolean isViolatedBy(double value) {
        return value < minValue || value > maxValue;
    }

    
    public boolean isExceeded(double value) {
        return active && isViolatedBy(value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Threshold)) return false;
        return id.equals(((Threshold) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Threshold{id='" + id + "', equipmentId='" + equipmentId
                + "', metric=" + metric.name() + ", min=" + minValue
                + ", max=" + maxValue + " " + getUnit() + ", severity=" + severity
                + ", active=" + active + "}";
    }
}