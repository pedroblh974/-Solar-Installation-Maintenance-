import java.util.ArrayList;
public class EquipmentService {

   private EquipmentRepository repository;

    public EquipmentService() {
       repository = new EquipmentRepository();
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

    public void EquipmentStatus(String id, boolean status) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment != null) {
            equipment.setStatus(status);
        }
    }

    public void LastMaintenanceDate(String id, String lastMaintenanceDate) {
        Equipment equipment = repository.getEquipmentById(id);
        if (equipment != null) {
            equipment.setLastMaintenanceDate(lastMaintenanceDate);
        }
    }

}