package model;

public class Inverter extends Equipment {

    private String type;
    private double ratedPowerKw;
    private double maxInputVoltage;
    private double maxInputCurrent;
    private double outputVoltage;
    private double efficiency;
    private double frequencyHz;
    private int phases;


    public Inverter(String id, String name, String model, String installationId, boolean status, String lastMaintenanceDate, String type, double ratedPowerKw, double maxInputVoltage, double maxInputCurrent, double outputVoltage, double efficiency, double frequencyHz, int phases) {
        super(id, name, model, installationId, status, lastMaintenanceDate);
        this.type = DomainValidation.requireText(type, "Inverter Type");
        this.ratedPowerKw = DomainValidation.requirePositive(ratedPowerKw, "Rated Power");
        this.maxInputVoltage = DomainValidation.requirePositive(maxInputVoltage, "Max Input Voltage");
        this.maxInputCurrent = DomainValidation.requirePositive(maxInputCurrent, "Max Input Current");
        this.outputVoltage = DomainValidation.requirePositive(outputVoltage, "Output Voltage");
        this.efficiency = DomainValidation.requireInRange(efficiency, 0, 100, "Efficiency");
        this.frequencyHz = DomainValidation.requirePositive(frequencyHz, "Frequency");
        this.phases = (int) DomainValidation.requireInRange(phases, 1, 3, "Phases");
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = DomainValidation.requireText(type, "Inverter Type");
    }

    public double getRatedPowerKw() {
        return ratedPowerKw;
    }

    public void setRatedPowerKw(double ratedPowerKw) {
        this.ratedPowerKw = DomainValidation.requirePositive(ratedPowerKw, "Rated Power");
    }

    public double getMaxInputVoltage() {
        return maxInputVoltage;
    }

    public void setMaxInputVoltage(double maxInputVoltage) {
        this.maxInputVoltage = DomainValidation.requirePositive(maxInputVoltage, "Max Input Voltage");
    }

    public double getMaxInputCurrent() {
        return maxInputCurrent;
    }

    public void setMaxInputCurrent(double maxInputCurrent) {
        this.maxInputCurrent = DomainValidation.requirePositive(maxInputCurrent, "Max Input Current");
    }

    public double getOutputVoltage() {
        return outputVoltage;
    }

    public void setOutputVoltage(double outputVoltage) {
        this.outputVoltage = DomainValidation.requirePositive(outputVoltage, "Output Voltage");
    }

    public double getEfficiency() {
        return efficiency;
    }

    public void setEfficiency(double efficiency) {
        this.efficiency = DomainValidation.requireInRange(efficiency, 0, 100, "Efficiency");
    }

    public double getFrequencyHz() {
        return frequencyHz;
    }

    public void setFrequencyHz(double frequencyHz) {
        this.frequencyHz = DomainValidation.requirePositive(frequencyHz, "Frequency");
    }

    public int getPhases() {
        return phases;
    }

    public void setPhases(int phases) {
        this.phases = (int) DomainValidation.requireInRange(phases, 1, 3, "Phases");
    }

    public double calculateMaxInputPower() {
        return maxInputVoltage * maxInputCurrent;
    }

    public double calculateRatedOutputPowerW() {
        return ratedPowerKw * 1000;
    }

    public boolean isEfficiencyAcceptable(double minimumEfficiency) {
        DomainValidation.requireInRange( minimumEfficiency, 0, 100, "Minimum Efficiency");
        return efficiency >= minimumEfficiency;

}

    }

