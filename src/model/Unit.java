package model;

public enum Unit {
    WATT("W"),
    KILOWATT("kW"),
    KILOWATT_HOUR("kWh"),
    VOLT("V"),
    AMPERE("A"),
    CELSIUS("°C"),
    PERCENT("%"),
    HERTZ("Hz");

    private final String symbol;

    Unit(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}