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
        this.type = type;   
        this.ratedPowerKw = ratedPowerKw;
        this.maxInputVoltage = maxInputVoltage;
        this.maxInputCurrent = maxInputCurrent;
        this.outputVoltage = outputVoltage;
        this.efficiency = efficiency;
        this.frequencyHz = frequencyHz;
        this.phases = phases;
    }

    
    public double getEfficiency() {
        return efficiency;
    }
    public void setEfficiency(double efficiency) {
        this.efficiency = efficiency;
    }

    public double getRatedPowerKw() {
        return ratedPowerKw;
    }
    public void setRatedPowerKw(double ratedPowerKw) {
        this.ratedPowerKw = ratedPowerKw;
    }

    public double getMaxInputVoltage() {
        return maxInputVoltage;
    }
    public void setMaxInputVoltage(double maxInputVoltage) {
        this.maxInputVoltage = maxInputVoltage;
    }

    public double getMaxInputCurrent() {
        return maxInputCurrent;
    }
    public void setMaxInputCurrent(double maxInputCurrent) {
        this.maxInputCurrent = maxInputCurrent;
    }

    public double getOutputVoltage() {
        return outputVoltage;
    }
    public void setOutputVoltage(double outputVoltage) {
        this.outputVoltage = outputVoltage;
    }

    public double getFrequencyHz() {
        return frequencyHz;
    }
    public void setFrequencyHz(double frequencyHz) {
        this.frequencyHz = frequencyHz;
    }

    public int getPhases() {
        return phases;
    }
    public void setPhases(int phases) {
        this.phases = phases;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    
    public double calculateMaxInputPower() {
        return maxInputVoltage * maxInputCurrent;
    }

    public double calculateRatedOutputPowerW() {
        return ratedPowerKw * 1000; 
    }

    public boolean isEfficiencyAcceptable(double minimumEfficiency){
        return efficiency >= minimumEfficiency;
}
}