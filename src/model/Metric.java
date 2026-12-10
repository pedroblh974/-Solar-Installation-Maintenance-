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

//Creates a new Metric object.
    Metric(String label, Unit unit) {
        this.label = label;
        this.unit = unit;
    }

//Gets the values stored in this object.
    public String getLabel() {
        return label;
    }

    public Unit getUnit() {
        return unit;
    }

    @Override
//Returns a text description of this object.
    public String toString() {
        return label + " (" + unit.getSymbol() + ")";
    }
}