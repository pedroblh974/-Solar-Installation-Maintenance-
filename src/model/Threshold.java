package model;

import java.util.Objects;


public class Threshold implements Identifiable {

    private final String id;
    private final String equipmentId;
    private final Metric metric;
    private double minValue;
    private double maxValue;
    private boolean active;

//Creates a new Threshold object.
    public Threshold(String id, String equipmentId, Metric metric,double minValue, double maxValue, boolean active) {
        this.id = DomainValidation.requireText(id, "Threshold id");
        this.equipmentId = requireEquipmentId(equipmentId);
        if (metric == null) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Metric is required");
        }
        this.metric = metric;
        setRange(minValue, maxValue);
    
        this.active = active;
    }

//Creates an object using the given values.
   public static Threshold of(String id, String equipmentId, Metric metric,
                               String minText, String maxText, boolean active) {
        double min = DomainValidation.requireNumber(minText, "Minimum value");
        double max = DomainValidation.requireNumber(maxText, "Maximum value");
//Creates a new Threshold object.
        return new Threshold(id, equipmentId, metric, min, max, active);
    }

//Checks that  equipment id is valid.
    private static String requireEquipmentId(String equipmentId) {
        String value = DomainValidation.requireText(equipmentId, "Equipment id");
        if (!DomainValidation.isValidEquipmentId(value)) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Invalid equipment id: " + value);
        }
        return value;
    }

//Sets the values stored in this object.
    private void setRange(double min, double max) {
        double checkedMin = DomainValidation.requireInRange(
                min, -Double.MAX_VALUE, Double.MAX_VALUE, "Minimum value");
        double checkedMax = DomainValidation.requireInRange(
                max, -Double.MAX_VALUE, Double.MAX_VALUE, "Maximum value");
        if (checkedMin > checkedMax) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(
                    "Minimum value (" + checkedMin + ") must not exceed maximum value (" + checkedMax + ")");
        }
        this.minValue = checkedMin;
        this.maxValue = checkedMax;
    }

    @Override
//Gets the values stored in this object.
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


    public boolean isActive() {
        return active;
    }

//Activates this item.
    public void activate() {
        this.active = true;
    }

//Deactivates this item.
    public void deactivate() {
        this.active = false;
    }

//Updates this object.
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
//Checks whether two objects are equal.
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Threshold)) return false;
        return id.equals(((Threshold) o).id);
    }

    @Override
//Returns the hash code of this object.
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
//Returns a text description of this object.
    public String toString() {
        return "Threshold{id='" + id + "', equipmentId='" + equipmentId
                + "', metric=" + metric.name() + ", min=" + minValue
                + ", max=" + maxValue + " " + getUnit() + ", active=" + active + "}";
    }
}