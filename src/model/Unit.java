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

//Creates a new Unit object.
    Unit(String symbol) {
        this.symbol = symbol;
    }

//Gets the values stored in this object.
    public String getSymbol() {
        return symbol;
    }

    @Override
//Returns a text description of this object.
    public String toString() {
        return symbol;
    }
}