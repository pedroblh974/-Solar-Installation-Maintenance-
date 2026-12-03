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

    public Panel(String name, double ratedPowerW, String type, double voltageVmp, double currentImp,double openCircuitVoltage, double shortCircuitCurrent, double efficiency, double tilt ,String id, String name, String model,String installationId,boolean status,String lastMaintenanceDate) {
        super(id, name, model, installationId, status, lastMaintenanceDate);
        this.ratedPowerW = ratedPowerW;
        this.type = type;
        this.voltageVmp = voltageVmp;
        this.currentImp = currentImp;
        this.openCircuitVoltage = openCircuitVoltage;
        this.shortCircuitCurrent = shortCircuitCurrent;
        this.efficiency = efficiency;
        this.tilt = tilt;
    }
    public double getRatedPowerW() {
        return ratedPowerW;
    }
    public void setRatedPowerW(double ratedPowerW) {
        this.ratedPowerW = ratedPowerW;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public double getVoltageVmp() {
        return voltageVmp;
    }
    public void setVoltageVmp(double voltageVmp) {
        this.voltageVmp = voltageVmp;
    }

    public double getCurrentImp() {
        return currentImp;
    }
    public void setCurrentImp(double currentImp) {
        this.currentImp = currentImp;
    }

    public double getOpenCircuitVoltage() {
        return openCircuitVoltage;
    }
    public void setOpenCircuitVoltage(double openCircuitVoltage) {
        this.openCircuitVoltage = openCircuitVoltage;
    }

    public double getShortCircuitCurrent() {
        return shortCircuitCurrent;
    }
    public void setShortCircuitCurrent(double shortCircuitCurrent) {
        this.shortCircuitCurrent = shortCircuitCurrent;
    }

    public double getEfficiency() {
        return efficiency;
    }
    public void setEfficiency(double efficiency) {
        this.efficiency = efficiency;
    }

    public double getTilt() {
        return tilt;
    }
    public void setTilt(double tilt) {
        this.tilt = tilt;
    }

    public double calculateMaximumPower(){
        return voltageVmp * currentImp;
    }

    public boolean isEfficiencyAcceptable(double minimumEfficiency){
        return efficiency >= minimumEfficiency;
    }

    public boolean isVoltageCompatible(double maxVoltage){
        return openCircuitVoltage <= maxVoltage;
    }
    
} 