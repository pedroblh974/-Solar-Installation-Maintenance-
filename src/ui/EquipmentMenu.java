package ui;

import exception.SolarException;
import java.util.ArrayList;
import java.util.Scanner;

import model.Battery;
import model.DomainValidation;
import model.Equipment;
import model.Inverter;
import model.Panel;
import service.EquipmentService;

public class EquipmentMenu {

    private final Scanner scanner;
    private final EquipmentService equipmentService;

    public EquipmentMenu(Scanner scanner, EquipmentService equipmentService) {
        this.scanner = scanner;
        this.equipmentService = equipmentService;
    }

    public void run() {
        boolean back = false;
        while (!back) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addEquipment();
                        break;
                    case "2":
                        findEquipmentById();
                        break;
                    case "3":
                        printEquipments(equipmentService.getAllEquipment());
                        break;
                    case "4":
                        removeEquipment();
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SolarException | IllegalArgumentException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Equipment ===");
        System.out.println("1. Add an equipment");
        System.out.println("2. Find an equipment by id");
        System.out.println("3. List all equipment");
        System.out.println("4. Remove an equipment");
        System.out.println("0. Back");
        System.out.print("Your choice: ");
    }

    //  Actions

    private void addEquipment() {
        String id = askEquipmentId();
        String name = ask("Equipment name");
        String installationId = ask("Installation id");
        boolean status = askBoolean("Equipment status (true/false)");
        String lastMaintenanceDate = ask("Last maintenance date");

        Equipment equipment = askEquipmentType(
                id, name, installationId, status, lastMaintenanceDate);

        equipmentService.addEquipment(equipment);
        System.out.println("Equipment saved: " + equipment.getId());
    }

    private Equipment askEquipmentType(String id, String name, String installationId,
                                       boolean status, String lastMaintenanceDate) {
        while (true) {
            System.out.println("Equipment types:");
            System.out.println("  1. Battery");
            System.out.println("  2. Panel");
            System.out.println("  3. Inverter");
            String type = ask("Type number");

            switch (type) {
                case "1":
                    return askBattery(id, name, installationId, status, lastMaintenanceDate);
                case "2":
                    return askPanel(id, name, installationId, status, lastMaintenanceDate);
                case "3":
                    return askInverter(id, name, installationId, status, lastMaintenanceDate);
                default:
                    System.out.println("Invalid type, try again.");
            }
        }
    }

    private Battery askBattery(String id, String name, String installationId,
                               boolean status, String lastMaintenanceDate) {
        double capacity = askDouble("Capacity");
        double normalVoltage = askDouble("Normal voltage");
        double maxChargeCurrent = askDouble("Max charge current");
        double maxDischargeCurrent = askDouble("Max discharge current");
        double depthOfDischarge = askDouble("Depth of discharge");
        int cycleCount = askInt("Cycle count");
        int maxCycleCount = askInt("Max cycle count");
        double stateOfHealth = askDouble("State of health");
        double temperature = askDouble("Temperature");

        return new Battery(id, name, installationId, status, lastMaintenanceDate,
                capacity, normalVoltage, maxChargeCurrent, maxDischargeCurrent,
                depthOfDischarge, cycleCount, maxCycleCount, stateOfHealth, temperature);
    }

    private Panel askPanel(String id, String name, String installationId,
                           boolean status, String lastMaintenanceDate) {
        double ratedPowerW = askDouble("Rated power (W)");
        String panelType = ask("Panel type");
        double voltageVmp = askDouble("Voltage Vmp");
        double currentImp = askDouble("Current Imp");
        double openCircuitVoltage = askDouble("Open circuit voltage");
        double shortCircuitCurrent = askDouble("Short circuit current");
        double efficiency = askDouble("Efficiency");
        double tilt = askDouble("Tilt");

        return new Panel(id, name, installationId, status, lastMaintenanceDate,
                ratedPowerW, panelType, voltageVmp, currentImp,
                openCircuitVoltage, shortCircuitCurrent, efficiency, tilt);
    }

    private Inverter askInverter(String id, String name, String installationId,
                                 boolean status, String lastMaintenanceDate) {
        String inverterType = ask("Inverter type");
        double ratedPowerKw = askDouble("Rated power (kW)");
        double maxInputVoltage = askDouble("Max input voltage");
        double maxInputCurrent = askDouble("Max input current");
        double outputVoltage = askDouble("Output voltage");
        double efficiency = askDouble("Efficiency");
        double frequencyHz = askDouble("Frequency (Hz)");

        return new Inverter(id, name, installationId, status, lastMaintenanceDate,
                inverterType, ratedPowerKw, maxInputVoltage, maxInputCurrent,
                outputVoltage, efficiency, frequencyHz);
    }

    private void findEquipmentById() {
        String id = ask("Equipment id (EQ-...)");
        Equipment equipment = equipmentService.getEquipmentById(id);
        if (equipment == null) {
            System.out.println("Equipment not found.");
            return;
        }
        System.out.println("Equipment found: " + describe(equipment));
    }

    private void removeEquipment() {
        String id = ask("Equipment id (EQ-...)");
        if (equipmentService.getEquipmentById(id) == null) {
            System.out.println("Equipment not found.");
            return;
        }
        equipmentService.removeEquipmentById(id);
        System.out.println("Equipment removed.");
    }

    private void printEquipments(ArrayList<Equipment> equipments) {
        if (equipments.isEmpty()) {
            System.out.println("No equipment found.");
            return;
        }
        for (Equipment equipment : equipments) {
            System.out.println(describe(equipment));
        }
    }

    private String describe(Equipment equipment) {
        return equipment.getId() + ": " + equipment.getName()
                + ", Status: " + equipment.isStatus()
                + ", Last Maintenance Date: " + equipment.getLastMaintenanceDate();
    }

    // ---------- Input helpers ----------

    private String ask(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    private int askInt(String label) {
        while (true) {
            try {
                return Integer.parseInt(ask(label));
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number, try again.");
            }
        }
    }

    private double askDouble(String label) {
        while (true) {
            try {
                return Double.parseDouble(ask(label));
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number, try again.");
            }
        }
    }

    private boolean askBoolean(String label) {
        while (true) {
            String input = ask(label);
            if (input.equalsIgnoreCase("true")) {
                return true;
            }
            if (input.equalsIgnoreCase("false")) {
                return false;
            }
            System.out.println("Please type true or false.");
        }
    }

    private String askEquipmentId() {
        while (true) {
            String id = ask("Equipment id (EQ-...)");
            if (!DomainValidation.isValidEquipmentId(id)) {
                System.out.println("Invalid equipment id (expected format EQ-xxx), try again.");
                continue;
            }
            if (equipmentExists(id)) {
                System.out.println("Equipment id already exists, try again.");
                continue;
            }
            return id;
        }
    }
    private boolean equipmentExists(String id) {
    try {
        return equipmentService.getEquipmentById(id) != null;
    } catch (SolarException exception) {
        return false;
    }
}
}