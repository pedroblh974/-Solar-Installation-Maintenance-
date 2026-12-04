package repository;

import java.util.ArrayList;
import model.Equipment;

public class EquipmentRepository {
    private ArrayList <Equipment> equipmentList;
    public EquipmentRepository() {
        this.equipmentList = new ArrayList<>();
    }
    public void addEquipment(Equipment equipment) {
        this.equipmentList.add(equipment);
    }
    public Equipment getEquipmentById(String id) {
        for (Equipment equipment : equipmentList) {
            if (equipment.getId().equals(id)) {
                return equipment;
            }
        }
        return null; 
    }
    public ArrayList<Equipment> getAllEquipment() {
        return equipmentList;
    }
    public void removeEquipmentById(String id) {
        Equipment equipment = getEquipmentById(id);
        if (equipment != null) {
            equipmentList.remove(equipment);
        }
    }
}