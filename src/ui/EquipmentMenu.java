import java.util.Scanner;
public class EquipmentMenu {
     public static void display(EquipmentService service) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        while (choice !=0) {
         System.out.println("Equipment Menu:");
         System.out.println("1. Add Equipment");
         System.out.println("2. Search Equipment ");
         System.out.println("3. Display all Equipment");
         System.out.println("4. Remove Equipment ");
         System.out.println("0. Back to Main Menu");
         System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Enter Equipment ID: ");
                String id = sc.nextLine();
                System.out.print("Enter Equipment Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Equipment Model: ");
                String model = sc.nextLine();
                System.out.print("Enter Installation ID: ");
                String installationId = sc.nextLine();
                System.out.print("Enter Equipment Status (true/false): ");
                boolean status = sc.nextBoolean();
                System.out.print("Enter Last Maintenance Date: ");
                String lastMaintenanceDate = sc.nextLine();
                Equipment equipment = new Equipment(id, name, model, installationId, status, lastMaintenanceDate);
                service.addEquipment(equipment);
            } else if (choice == 2) {
                System.out.print("Enter Equipment ID to search: ");
                String id = sc.nextLine ();
                Equipment equipment = service.getEquipmentById(id);
                if (equipment != null) {
                    System.out.println("Equipment Found: " + equipment.getName() + ", Model: " + equipment.getModel() + ", Status: " + equipment.isStatus() + ", Last Maintenance Date: " + equipment.getLastMaintenanceDate());
                } else {
                    System.out.println("Equipment not found.");
                }
            } else if (choice == 3) {
                System.out.println("All Equipment:");
                for (Equipment equipment : service.getAllEquipment()) {
                    System.out.println(equipment.getId() + ": " + equipment.getName() + ", Model: " + equipment.getModel() + ", Status: " + equipment.isStatus() + ", Last Maintenance Date: " + equipment.getLastMaintenanceDate());
                }
            } else if (choice == 4) {
                System.out.println("Enter Equipment ID to remove: ");
                String id = sc.nextLine();
                service.removeEquipmentById(id);
            } else if (choice != 0) {
                System.out.println("Invalid choice.Try again.");
            }
        }
     }

}