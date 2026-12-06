package model;


public enum Metric {
    POWER_OUTPUT("Puissance de sortie", Unit.KILOWATT),
    ENERGY_PRODUCED("Énergie produite", Unit.KILOWATT_HOUR),
    VOLTAGE("Tension", Unit.VOLT),
    CURRENT("Courant", Unit.AMPERE),
    TEMPERATURE("Température", Unit.CELSIUS),
    BATTERY_LEVEL("Niveau de batterie", Unit.PERCENT),
    GRID_FREQUENCY("Fréquence réseau", Unit.HERTZ);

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