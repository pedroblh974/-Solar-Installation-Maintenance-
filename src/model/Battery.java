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

    public Battery(String id, String name, String model, String installationId,boolean status, String lastMaintenanceDate,double capacity, double normalVoltage,double maxChargeCurrent, double maxDischargeCurrent,double depthOfDischarge, int cycleCount,int maxCycleCount, double stateOfHealth){
        super(id, name, model, installationId, status, lastMaintenanceDate);
        this.capacity = capacity;
        this.normalVoltage = normalVoltage;
        this.maxChargeCurrent = maxChargeCurrent;
        this.maxDischargeCurrent = maxDischargeCurrent;
        this.depthOfDischarge = depthOfDischarge;
        this.cycleCount = cycleCount;
        this.maxCycleCount = maxCycleCount;
        this.stateOfHealth = stateOfHealth;
    }

        public double getCapacity() {
        return capacity;
    }
    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public double getNormalVoltage() {
        return normalVoltage;
    }
    public void setNormalVoltage(double normalVoltage) {
        this.normalVoltage = normalVoltage;
    }

    public double getMaxChargeCurrent() {
        return maxChargeCurrent;
    }
    public void setMaxChargeCurrent(double maxChargeCurrent) {
        this.maxChargeCurrent = maxChargeCurrent;
    }

    public double getMaxDischargeCurrent() {
        return maxDischargeCurrent;
    }
    public void setMaxDischargeCurrent(double maxDischargeCurrent) {
        this.maxDischargeCurrent = maxDischargeCurrent;
    }

    public double getDepthOfDischarge() {
        return depthOfDischarge;
    }
    public void setDepthOfDischarge(double depthOfDischarge) {
        this.depthOfDischarge = depthOfDischarge;
    }

    public int getCycleCount() {
        return cycleCount;
    }
    public void setCycleCount(int cycleCount) {
        this.cycleCount = cycleCount;
    }

    public int getMaxCycleCount() {
        return maxCycleCount;
    }
    public void setMaxCycleCount(int maxCycleCount) {
        this.maxCycleCount = maxCycleCount;
    }

    public double getStateOfHealth() {
        return stateOfHealth;
    }
    public void setStateOfHealth(double stateOfHealth) {
        this.stateOfHealth = stateOfHealth;
    }
    
    public double calculateUsedCapacity() {
        return capacity*(depthOfDischarge/100);
    }
    
    public double calculateMaxChargePower() {
        return normalVoltage * maxChargeCurrent;
    }

    public double calculateMaxDischargePower() {
        return normalVoltage * maxDischargeCurrent;
    }

    public boolean isCycleLimitReached() {
        return cycleCount >= maxCycleCount;
    }

    public int calculateRemainingCycles() {
        if (cycleCount >= maxCycleCount) {
            return 0;
        }
        return maxCycleCount - cycleCount;
    }
}
