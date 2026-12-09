package ui;

import java.util.Scanner;
import model.Battery;
import model.Equipment;
import model.Inverter;
import model.Panel;
import service.EquipmentService;

public class EquipmentMenu {
     public static void display(Scanner sc, EquipmentService service) {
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
             sc.nextLine();

            if (choice == 1) {
                System.out.println("Enter Equipment ID: ");
                String id = sc.nextLine();
                System.out.println("Enter Equipment Name: ");
                String name = sc.nextLine();
                System.out.println("Enter Equipment Model: ");
                String model = sc.nextLine();
                System.out.println("Enter Installation ID: ");
                String installationId = sc.nextLine();
                System.out.println("Enter Equipment Status (true/false): ");
                boolean status = sc.nextBoolean();
                sc.nextLine();
                System.out.println("Enter Last Maintenance Date: ");
                String lastMaintenanceDate = sc.nextLine();

                Equipment equipment = null;
                System.out.println("Choose the type of equipment to add:");
                System.out.println("1.Battery");
                System.out.println("2.Panel");
                System.out.println("3.Inverter");

                int typeChoice = sc.nextInt();
                sc.nextLine();

                if (typeChoice ==1){

                System.out.println("Enter Capacity:");
                double capacity = sc.nextDouble();

                 System.out.println("Enter Normal Voltage:");
                double normalVoltage = sc.nextDouble();

                 System.out.println("Enter Max Charge Current:");
                double maxChargeCurrent = sc.nextDouble();

                System.out.println("Enter Max Discharge Current:");
                double maxDischargeCurrent = sc.nextDouble();

                  System.out.println("Enter Depth Of Discharge:");
                 double depthOfDischarge = sc.nextDouble();

                System.out.println("Enter Cycle Count:");
                int cycleCount = sc.nextInt();

                 System.out.println("Enter Max Cycle Count:");
                 int maxCycleCount = sc.nextInt();

                System.out.println("Enter State Of Health:");
                double stateOfHealth = sc.nextDouble();
                System.out.println("Enter Temperature:");
                double temperature = sc.nextDouble();
                equipment = new Battery(id, name, model, installationId, status, lastMaintenanceDate, capacity, normalVoltage, maxChargeCurrent, maxDischargeCurrent, depthOfDischarge, cycleCount, maxCycleCount, stateOfHealth, temperature);
                } 
                else if (typeChoice ==2){
                System.out.println("Enter Rated Power (W):");
                double ratedPowerW = sc.nextDouble();

                sc.nextLine();
                System.out.println("Enter Panel Type:");
                String panelType = sc.nextLine();

                System.out.println("Enter Voltage Vmp:");
                double voltageVmp = sc.nextDouble();

                System.out.println("Enter Current Imp:");
                double currentImp = sc.nextDouble();

                System.out.println("Enter Open Circuit Voltage:");
                double openCircuitVoltage = sc.nextDouble();

                System.out.println("Enter Short Circuit Current:");
                double shortCircuitCurrent = sc.nextDouble();

                System.out.println("Enter Efficiency:");
                double efficiency = sc.nextDouble();

                System.out.println("Enter Tilt:");
                double tilt = sc.nextDouble();
                equipment = new Panel(id, name, model, installationId, status, lastMaintenanceDate, ratedPowerW, panelType, voltageVmp, currentImp, openCircuitVoltage, shortCircuitCurrent, efficiency, tilt);
                }
                 else if (typeChoice ==3){
                System.out.println("Enter Inverter Type:");
                String inverterType = sc.nextLine();

                System.out.println("Enter Rated Power (KW):");
                double ratedPowerKw = sc.nextDouble();

                System.out.println("Enter Max Input Voltage:");
                double maxInputVoltage = sc.nextDouble();

                System.out.println("Enter Max Input Current:");
                double maxInputCurrent = sc.nextDouble();

                System.out.println("Enter Output Voltage:");
                double outputVoltage = sc.nextDouble();

                System.out.println("Enter Efficiency:");
                double efficiency = sc.nextDouble();

                System.out.println("Enter Frequency (Hz):");
                double frequencyHz = sc.nextDouble();

                System.out.println("Enter Number of Phases:");
                int phases = sc.nextInt();

                equipment = new Inverter(id, name, model, installationId, status, lastMaintenanceDate, inverterType, ratedPowerKw, maxInputVoltage, maxInputCurrent, outputVoltage, efficiency, frequencyHz, phases);
                } 
                
                if (equipment != null) {
                    service.addEquipment(equipment);
                }else {
                    System.out.println("Invalid equipment type.");
                }

            } else if (choice == 2) {
                System.out.println("Enter Equipment ID to search: ");
                String id = sc.nextLine ();
                Equipment equipment = service.getEquipmentById(id);
                if (equipment != null) {
                    System.out.println("Equipment Found: " + equipment.getName() + ", Model: " + equipment.getModel() + ", Status: " + equipment.isStatus() + ", Last Maintenance Date: " + equipment.getLastMaintenanceDate());
                } else {
                    System.out.println("Equipment not found.");
                }

            } else if (choice == 3) {
                System.out.println("All Equipment:");
                if (service.getAllEquipment().isEmpty()) {
                    System.out.println("No equipment found.");
                } else {
                    for (Equipment equipment : service.getAllEquipment()) {
                        System.out.println(equipment.getId() + ": " + equipment.getName() + ", Model: " + equipment.getModel() + ", Status: " + equipment.isStatus() + ", Last Maintenance Date: " + equipment.getLastMaintenanceDate());
                    }
                }
               
            } else if (choice == 4) {
                System.out.println("Enter Equipment ID to remove: ");
                String id = sc.nextLine();
                Equipment equipment = service.getEquipmentById(id);
                if (equipment != null){
                service.removeEquipmentById(id);
                System.out.println("Equipment removed."); }
                else {
                    System.out.println("Equipment not found.");
                }

            } else if (choice != 0) {
                System.out.println("Invalid choice.Try again.");
            }
        }
     }

}