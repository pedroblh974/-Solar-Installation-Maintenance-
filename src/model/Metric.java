package model;


public enum Metric {
    POWER_OUTPUT("POWER_OUTPUT", Unit.KILOWATT),
    ENERGY_PRODUCED("ENERGY_PRODUCED", Unit.KILOWATT_HOUR),
    VOLTAGE("VOLTAGE", Unit.VOLT),
    CURRENT("CURRENT", Unit.AMPERE),
    TEMPERATURE("TEMPERATURE", Unit.CELSIUS),
    BATTERY_LEVEL("BATTERY_LEVEL", Unit.PERCENT),
    GRID_FREQUENCY("GRID_FREQUENCY", Unit.HERTZ);

    private final String label;
    private final Unit unit;

    Metric(String label, Unit unit) {
        this.label = label;
        this.unit = unit;
    }

    public String getLabel() {
        return label;
    }

    public Unit getUnit() {
        return unit;
    }

    @Override
    public String toString() {
        return label + " (" + unit.getSymbol() + ")";
    }
}