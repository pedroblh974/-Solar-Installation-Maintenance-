package service;

import java.util.ArrayList;
import model.Battery;
import model.Equipment;
import model.Inverter;
import model.Panel;
import repository.EquipmentRepository;

public class EquipmentService {

    private EquipmentRepository repository;


//Creates a new EquipmentService object.
    public EquipmentService(EquipmentRepository repository) {
        this.repository = repository;
    }

//Adds new equipment.
    public void addEquipment(Equipment equipment) {
        repository.addEquipment(equipment);
    }

//Gets the values stored in this object.
    public Equipment getEquipmentById(String id) {
        return repository.getEquipmentById(id);
    }

    public ArrayList<Equipment> getAllEquipment() {
        return repository.getAllEquipment();
    }

//Removes equipment using its ID.
    public void removeEquipmentById(String id) {
        repository.removeEquipmentById(id);
    }

//Handles equipment status.
    public void equipmentStatus(String id, boolean status) {
        Equipment equipment = repository.getEquipmentById(id);
        equipment.setStatus(status);
        repository.saveChanges();
    }

//Handles last maintenance date.
    public void lastMaintenanceDate(String id, String lastMaintenanceDate) {
        Equipment equipment = repository.getEquipmentById(id);
        equipment.setLastMaintenanceDate(lastMaintenanceDate);
        repository.saveChanges();
    }

//Calculates the usable battery capacity.
    public double calculateUsableCapacity(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            return battery.calculateUsableCapacity();
        }
        return 0.0;
    }

//Calculates the maximum charging power.
    public double calculateMaxChargePower(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            return battery.calculateMaxChargePower();
        }
        return 0.0;
    }

//Calculates the maximum discharging power.
    public double calculateMaxDischargePower(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            return battery.calculateMaxDischargePower();
        }
        return 0.0;
    }

    public boolean isCycleLimitReached(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            return battery.isCycleLimitReached();
        }
        return false;
    }

//Calculates the remaining battery cycles.
    public int calculateRemainingCycles(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            return battery.calculateRemainingCycles();
        }
        return 0;
    }

    public double getBatteryTemperature(String id) {
        Equipment equipment = repository.getEquipmentById(id);

        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            return battery.getTemperature();
        }

        return 0.0;
    }

//Updates  battery temperature.
    public void updateBatteryTemperature(String id, double temperature) {
        Equipment equipment = repository.getEquipmentById(id);

        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            battery.setTemperature(temperature);
        }
    }

//Calculates the maximum power.
    public double calculateMaximumPower(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Panel) {
            Panel panel = (Panel) equipment;
            return panel.calculateMaximumPower();
        }
        return 0.0;
    }

    public boolean isPanelEfficiencyAcceptable(String id, double minimumEfficiency) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Panel) {
            Panel panel = (Panel) equipment;
            return panel.isEfficiencyAcceptable(minimumEfficiency);
        }
        return false;
    }

    public boolean isPanelVoltageCompatible(String id, double maxVoltage) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Panel) {
            Panel panel = (Panel) equipment;
            return panel.isVoltageCompatible(maxVoltage);
        }
        return false;
    }

//Calculates the maximum input power.
    public double calculateMaxInputPower(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Inverter) {
            Inverter inverter = (Inverter) equipment;
            return inverter.calculateMaxInputPower();
        }
        return 0.0;
    }

//Calculates the rated output power.
    public double calculateRatedOutputPowerW(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Inverter) {
            Inverter inverter = (Inverter) equipment;
            return inverter.calculateRatedOutputPowerW();
        }
        return 0.0;
    }

    public boolean isInverterEfficiencyAcceptable(String id, double minimumEfficiency) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Inverter) {
            Inverter inverter = (Inverter) equipment;
            return inverter.isEfficiencyAcceptable(minimumEfficiency);
        }
        return false;
    }

}
