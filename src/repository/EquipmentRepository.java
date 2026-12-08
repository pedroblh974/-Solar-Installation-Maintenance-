package repository;

import model.Equipment;
import exception.DuplicateIdException;
import exception.UnknownEquipmentException;
import java.util.ArrayList;
import model.Equipment;

public class EquipmentRepository {
    private ArrayList <Equipment> equipmentList;
    public EquipmentRepository() {
        this.equipmentList = new ArrayList<>();
    }
   public void addEquipment(Equipment equipment) {
        for (Equipment e : equipmentList) {
            if (e.getId().equals(equipment.getId())) {
                throw new DuplicateIdException(equipment.getId());
            }
        }
        equipmentList.add(equipment);
    }

    public Equipment getEquipmentById(String id) {
    for (Equipment equipment : equipmentList) {
        if (equipment.getId().equals(id)) {
            return equipment;
        }
    }

    throw new UnknownEquipmentException(id);
}

    public ArrayList<Equipment> getAllEquipment() {
        return equipmentList;
    }
    public void removeEquipmentById(String id) {
        Equipment equipment = getEquipmentById(id);
            equipmentList.remove(equipment);
        }

    }