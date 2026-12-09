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

    public Reading(String id, String equipmentId, Metric metric, double value,
                   Unit unit, String dateTime, String source, String operator) {
        this.id = DomainValidation.isValidReadingId(id) ? id : DomainValidation.requireText(id, "Id");
        this.equipmentId = requireEquipmentId(equipmentId);
        this.metric = requireMetric(metric);
        this.value = DomainValidation.requireInRange(
                value, -Double.MAX_VALUE, Double.MAX_VALUE, "Value");
        this.unit = requireUnit(unit, this.metric);
        this.dateTime = requireDateTime(dateTime);
        this.source = DomainValidation.requireText(source, "Source");
        this.operator = operator == null ? "" : operator.trim();
    }

   
    public Reading(String id, String equipmentId, Metric metric, double value,
                   String dateTime, String source, String operator) {
        this(id, equipmentId, metric, value, requireMetric(metric).getUnit(),
                dateTime, source, operator);
    }

    public static Reading of(String id, String equipmentId, Metric metric, String valueText,
                             String dateTime, String source, String operator) {
        double value = DomainValidation.requireNumber(valueText, "Value");
        return new Reading(id, equipmentId, metric, value, dateTime, source, operator);
    }

    private static Metric requireMetric(Metric metric) {
        if (metric == null) {
            throw new IllegalArgumentException("Metric is required");
        }
        return metric;
    }

    private static Unit requireUnit(Unit unit, Metric metric) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit is required");
        }
        if (unit != metric.getUnit()) {
            throw new IllegalArgumentException(
                    "Unit " + unit + " does not match metric " + metric.name()
                            + " (expected " + metric.getUnit() + ")");
        }
        return unit;
    }

    private static String requireEquipmentId(String equipmentId) {
        String value = DomainValidation.requireText(equipmentId, "Equipment id");
        if (!DomainValidation.isValidEquipmentId(value)) {
            throw new IllegalArgumentException("Invalid equipment id: " + value);
        }
        return value;
    }

    private static String requireDateTime(String value) {
        String text = DomainValidation.requireText(value, "Date and time");
        try {
            LocalDateTime.parse(text);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException(
                    "Date and time must use ISO format yyyy-MM-ddTHH:mm:ss: " + text);
        }
        return text;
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reading)) return false;
        return id.equals(((Reading) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Reading{id='" + id + "', equipmentId='" + equipmentId
                + "', metric=" + metric.name() + ", value=" + value + " " + unit
                + ", dateTime='" + dateTime + "', source='" + source
                + "', operator='" + operator + "'}";
    }
}