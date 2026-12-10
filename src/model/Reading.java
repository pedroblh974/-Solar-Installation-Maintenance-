package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Objects;


public class Reading implements Identifiable {

    private final String id;
    private final String equipmentId;
    private final Metric metric;
    private final double value;
    private final Unit unit;
    private final String dateTime;
    private final String source;
    private final String operator;

//Creates a new Reading object.
    public Reading(String id, String equipmentId, Metric metric, double value,
                   Unit unit, String dateTime, String operator) {
        this(id, equipmentId, metric, value, unit, dateTime, "", operator);
    }

//Creates a new Reading object.
    public Reading(String id, String equipmentId, Metric metric, double value,
                   Unit unit, String dateTime, String source, String operator) {
        this.id = DomainValidation.requireReadingId(id);
        this.equipmentId = DomainValidation.requireEquipmentId(equipmentId);
        this.metric = requireMetric(metric);
        this.value = DomainValidation.requireInRange(
                value, -Double.MAX_VALUE, Double.MAX_VALUE, "Value");
        this.unit = requireUnit(unit, this.metric);
        this.dateTime = requireDateTime(dateTime);
        this.source = source == null ? "" : source.trim();
        this.operator = operator == null ? "" : operator.trim();
    }


//Creates a new Reading object.
//Creates a new Reading object.
    public Reading(String id, String equipmentId, Metric metric, double value, String dateTime, String operator) {
        this(id, equipmentId, metric, value, requireMetric(metric).getUnit(),   dateTime, operator);
    }

//Creates a new Reading object.
//Creates a new Reading object.
    public Reading(String id, String equipmentId, Metric metric, double value,
                   String dateTime, String source, String operator) {
        this(id, equipmentId, metric, value, requireMetric(metric).getUnit(),
                dateTime, source, operator);
    }

//Creates an object using the given values.
    public static Reading of(String id, String equipmentId, Metric metric, String valueText,
                             String dateTime, String operator) {
//Creates an object using the given values.
        return of(id, equipmentId, metric, valueText, dateTime, "", operator);
    }

//Creates an object using the given values.
    public static Reading of(String id, String equipmentId, Metric metric, String valueText,
                             String dateTime, String source, String operator) {
        double value = DomainValidation.requireNumber(valueText, "Value");
//Creates a new Reading object.
        return new Reading(id, equipmentId, metric, value, dateTime, source, operator);
    }

//Checks that  metric is valid.
    private static Metric requireMetric(Metric metric) {
        if (metric == null) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Metric is required");
        }
        return metric;
    }

//Checks that  unit is valid.
    private static Unit requireUnit(Unit unit, Metric metric) {
        if (unit == null) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Unit is required");
        }
        if (unit != metric.getUnit()) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(
                    "Unit " + unit + " does not match metric " + metric.name()
                            + " (expected " + metric.getUnit() + ")");
        }
        return unit;
    }

//Checks that  date time is valid.
    private static String requireDateTime(String value) {
        String text = DomainValidation.requireText(value, "Date and time");
        try {
            LocalDateTime.parse(text);
        } catch (DateTimeParseException exception) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(
                    "Date and time must use ISO format yyyy-MM-ddTHH:mm:ss: " + text);
        }
        return text;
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

    public double getValue() {
        return value;
    }

    public Unit getUnit() {
        return unit;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getSource() {
        return source;
    }

    public String getOperator() {
        return operator;
    }

    @Override
//Checks whether two objects are equal.
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reading)) return false;
        return id.equals(((Reading) o).id);
    }

    @Override
//Returns the hash code of this object.
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
//Returns a text description of this object.
    public String toString() {
        return "Reading{id='" + id + "', equipmentId='" + equipmentId
                + "', metric=" + metric.name() + ", value=" + value + " " + unit
                + ", dateTime='" + dateTime + "', source='" + source
                + "', operator='" + operator + "'}";
    }
}