package model;

public class Battery extends Equipment {

    private double capacity;
    private double normalVoltage;
    private double maxChargeCurrent;
    private double maxDischargeCurrent;
    private double depthOfDischarge;
    private int cycleCount;
    private int maxCycleCount;
    private double stateOfHealth;
    private double temperature;

    // Creates a new Battery object.
    public Battery(String id, String name, String installationId, boolean status,
            String lastMaintenanceDate, double capacity, double normalVoltage,
            double maxChargeCurrent, double maxDischargeCurrent,
            double depthOfDischarge, int cycleCount, int maxCycleCount,
            double stateOfHealth, double temperature) {

        super(id, name, installationId, status, lastMaintenanceDate);
        this.capacity = DomainValidation.requirePositive(capacity, "Capacity");
        this.normalVoltage = DomainValidation.requirePositive(normalVoltage, "Normal Voltage");
        this.maxChargeCurrent = DomainValidation.requirePositive(maxChargeCurrent, "Max Charge Current");
        this.maxDischargeCurrent = DomainValidation.requirePositive(maxDischargeCurrent, "Max Discharge Current");
        this.depthOfDischarge = DomainValidation.requireInRange(depthOfDischarge, 0, 100, "Depth of Discharge");
        this.maxCycleCount = (int) DomainValidation.requireInRange(maxCycleCount, 1, Integer.MAX_VALUE,
                "Max Cycle Count");
        this.cycleCount = (int) DomainValidation.requireInRange(cycleCount, 0, this.maxCycleCount, "Cycle Count");
        this.stateOfHealth = DomainValidation.requireInRange(stateOfHealth, 0, 100, "State of Health");
        this.temperature = DomainValidation.requireInRange(temperature, -50, 100, "Temperature");
    }

    public Battery(String id, String installationId, boolean status,
            String lastMaintenanceDate, double capacity, double normalVoltage,
            double maxChargeCurrent, double maxDischargeCurrent,
            double depthOfDischarge, int cycleCount, int maxCycleCount,
            double stateOfHealth, double temperature) {
        this(id, id, installationId, status, lastMaintenanceDate, capacity, normalVoltage,
                maxChargeCurrent, maxDischargeCurrent, depthOfDischarge, cycleCount,
                maxCycleCount, stateOfHealth, temperature);
    }

    // Gets the values stored in this object.
    public double getCapacity() {
        return capacity;
    }

    // Sets the values stored in this object.
    public void setCapacity(double capacity) {
        this.capacity = DomainValidation.requirePositive(
                capacity, "Capacity");
    }

    public double getNormalVoltage() {
        return normalVoltage;
    }

    public void setNormalVoltage(double normalVoltage) {
        this.normalVoltage = DomainValidation.requirePositive(
                normalVoltage, "Normal Voltage");
    }

    public double getMaxChargeCurrent() {
        return maxChargeCurrent;
    }

    public void setMaxChargeCurrent(double maxChargeCurrent) {
        this.maxChargeCurrent = DomainValidation.requirePositive(
                maxChargeCurrent, "Max Charge Current");
    }

    public double getMaxDischargeCurrent() {
        return maxDischargeCurrent;
    }

    public void setMaxDischargeCurrent(double maxDischargeCurrent) {
        this.maxDischargeCurrent = DomainValidation.requirePositive(maxDischargeCurrent, "Max Discharge Current");
    }

    public double getDepthOfDischarge() {
        return depthOfDischarge;
    }

    public void setDepthOfDischarge(double depthOfDischarge) {
        this.depthOfDischarge = DomainValidation.requireInRange(depthOfDischarge, 0, 100, "Depth of Discharge");
    }

    public int getCycleCount() {
        return cycleCount;
    }

    public void setCycleCount(int cycleCount) {
        this.cycleCount = (int) DomainValidation.requireInRange(cycleCount, 0, maxCycleCount, "Cycle Count");
    }

    public int getMaxCycleCount() {
        return maxCycleCount;
    }

    public void setMaxCycleCount(int maxCycleCount) {
        DomainValidation.requireInRange(maxCycleCount, 1, Integer.MAX_VALUE, "Max Cycle Count");
        if (maxCycleCount < cycleCount) {
            // Handles illegal argument exception.
            throw new IllegalArgumentException("Max Cycle Count cannot be less than Cycle Count");
        }

        this.maxCycleCount = maxCycleCount;
    }

    public double getStateOfHealth() {
        return stateOfHealth;
    }

    public void setStateOfHealth(double stateOfHealth) {
        this.stateOfHealth = DomainValidation.requireInRange(stateOfHealth, 0, 100, "State of Health");
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = DomainValidation.requireInRange(temperature, -50, 100, "Temperature");
    }

    // Calculates the usable battery capacity.
    public double calculateUsableCapacity() {
        return capacity * (depthOfDischarge / 100);
    }

    // Calculates the maximum charging power.
    public double calculateMaxChargePower() {
        return normalVoltage * maxChargeCurrent;
    }

    // Calculates the maximum discharging power.
    public double calculateMaxDischargePower() {
        return normalVoltage * maxDischargeCurrent;
    }

    public boolean isCycleLimitReached() {
        return cycleCount >= maxCycleCount;
    }

    // Calculates the remaining battery cycles.
    public int calculateRemainingCycles() {
        return maxCycleCount - cycleCount;
    }
}
