package service;
import java.util.ArrayList;
import model.Battery;
import model.Equipment;
import model.Inverter;
import model.Panel;
import repository.EquipmentRepository;

public class EquipmentService {

    private EquipmentRepository repository;

    public EquipmentService(EquipmentRepository repository) {
        this.repository = repository;
    }

    public void addEquipment(Equipment equipment) {
        repository.addEquipment(equipment);
    }

    public Equipment getEquipmentById(String id) {
        return repository.getEquipmentById(id);
    }

    public ArrayList<Equipment> getAllEquipment() {
        return repository.getAllEquipment();
    }

    public void removeEquipmentById(String id) {
        repository.removeEquipmentById(id);
    }

   public void equipmentStatus(String id, boolean status) {
    Equipment equipment = repository.getEquipmentById(id);
    equipment.setStatus(status);
    repository.saveChanges();
}

   public void lastMaintenanceDate(String id, String lastMaintenanceDate) {
    Equipment equipment = repository.getEquipmentById(id);
    equipment.setLastMaintenanceDate(lastMaintenanceDate);
    repository.saveChanges();
}

    public double calculateUsableCapacity(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            return battery.calculateUsableCapacity();
        }
        return 0.0;
    }

    public double calculateMaxChargePower(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            return battery.calculateMaxChargePower();
        }
        return 0.0;
    }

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

    public int calculateRemainingCycles(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery) {
            Battery battery = (Battery) equipment;
            return battery.calculateRemainingCycles();
        }
        return 0;
    }

<<<<<<< HEAD

    public double getBatteryTemperature(String id) {
        Equipment equipment = repository.getEquipmentById(id);

      if (equipment instanceof Battery) {
        Battery battery = (Battery) equipment;
        return battery.getTemperature();
    }

    return 0.0;
}

    public void updateBatteryTemperature(String id, double temperature) {
        Equipment equipment = repository.getEquipmentById(id);

    if (equipment instanceof Battery) {
        Battery battery = (Battery) equipment;
        battery.setTemperature(temperature);
     }
   }

    public double calculateMaximumPower(String id){
=======
    public double calculateMaximumPower(String id) {
>>>>>>> 1216d25a33c28dc8e46b524f161b62437d3550b2
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Panel) {
            Panel panel = (Panel) equipment;
            return panel.calculateMaximumPower();
        }
        return 0.0;
    }

    public double getBatteryTemperature(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery battery) {
            return battery.getTemperature();
        }
        return 0.0;
    }

    public void updateBatteryTemperature(String id, double temperature) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Battery battery) {
            battery.setTemperature(temperature);
            repository.saveChanges();
        }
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

    public double calculateMaxInputPower(String id) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment instanceof Inverter) {
            Inverter inverter = (Inverter) equipment;
            return inverter.calculateMaxInputPower();
        }
        return 0.0;
    }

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
