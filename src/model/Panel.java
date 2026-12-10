package model;

public class Panel extends Equipment {

    private double ratedPowerW;
    private String type;
    private double voltageVmp;
    private double currentImp;
    private double openCircuitVoltage;
    private double shortCircuitCurrent;
    private double efficiency;
    private double tilt;

    // Creates a new Panel object.
    public Panel(String id, String name, String installationId, boolean status,
            String lastMaintenanceDate, double ratedPowerW, String type,
            double voltageVmp, double currentImp, double openCircuitVoltage,
            double shortCircuitCurrent, double efficiency, double tilt) {
        super(id, name, installationId, status, lastMaintenanceDate);
        this.ratedPowerW = DomainValidation.requirePositive(ratedPowerW, "Rated Power");
        this.type = DomainValidation.requireText(type, "Panel Type");
        this.voltageVmp = DomainValidation.requirePositive(voltageVmp, "Voltage Vmp");
        this.currentImp = DomainValidation.requirePositive(currentImp, "Current Imp");
        this.openCircuitVoltage = DomainValidation.requirePositive(openCircuitVoltage, "Open Circuit Voltage");
        this.shortCircuitCurrent = DomainValidation.requirePositive(shortCircuitCurrent, "Short Circuit Current");
        this.efficiency = DomainValidation.requireInRange(efficiency, 0, 100, "Efficiency");
        this.tilt = DomainValidation.requireInRange(tilt, 0, 90, "Tilt");
    }

    // Creates a new Panel object.
    public Panel(String id, String installationId, boolean status, String lastMaintenanceDate,
            double ratedPowerW, String type, double voltageVmp, double currentImp,
            double openCircuitVoltage, double shortCircuitCurrent,
            double efficiency, double tilt) {
        this(id, id, installationId, status, lastMaintenanceDate, ratedPowerW, type,
                voltageVmp, currentImp, openCircuitVoltage, shortCircuitCurrent,
                efficiency, tilt);
    }

    // Gets the values stored in this object.
    public double getRatedPowerW() {
        return ratedPowerW;
    }

    // Sets the values stored in this object.
    public void setRatedPowerW(double ratedPowerW) {
        this.ratedPowerW = DomainValidation.requirePositive(ratedPowerW, "Rated Power");
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = DomainValidation.requireText(type, "Panel Type");
    }

    public double getVoltageVmp() {
        return voltageVmp;
    }

    public void setVoltageVmp(double voltageVmp) {
        this.voltageVmp = DomainValidation.requirePositive(voltageVmp, "Voltage Vmp");
    }

    public double getCurrentImp() {
        return currentImp;
    }

    public void setCurrentImp(double currentImp) {
        this.currentImp = DomainValidation.requirePositive(currentImp, "Current Imp");
    }

    public double getOpenCircuitVoltage() {
        return openCircuitVoltage;
    }

    public void setOpenCircuitVoltage(double openCircuitVoltage) {
        this.openCircuitVoltage = DomainValidation.requirePositive(openCircuitVoltage, "Open Circuit Voltage");
    }

    public double getShortCircuitCurrent() {
        return shortCircuitCurrent;
    }

    public void setShortCircuitCurrent(double shortCircuitCurrent) {
        this.shortCircuitCurrent = DomainValidation.requirePositive(shortCircuitCurrent, "Short Circuit Current");
    }

    public double getEfficiency() {
        return efficiency;
    }

    public void setEfficiency(double efficiency) {
        this.efficiency = DomainValidation.requireInRange(efficiency, 0, 100, "Efficiency");
    }

    public double getTilt() {
        return tilt;
    }

    public void setTilt(double tilt) {
        this.tilt = DomainValidation.requireInRange(tilt, 0, 90, "Tilt");
    }

    // Calculates the maximum power.
    public double calculateMaximumPower() {
        return voltageVmp * currentImp;
    }

    public boolean isEfficiencyAcceptable(double minimumEfficiency) {
        DomainValidation.requireInRange(minimumEfficiency, 0, 100, "Minimum Efficiency");

        return efficiency >= minimumEfficiency;
    }

    public boolean isVoltageCompatible(double maxVoltage) {
        DomainValidation.requirePositive(maxVoltage, "Maximum Voltage");
        return openCircuitVoltage <= maxVoltage;
    }
}