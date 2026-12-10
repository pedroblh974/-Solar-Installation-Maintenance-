package ui;

import exception.SolarException;
import java.util.ArrayList;
import java.util.Scanner;

import model.Battery;
import model.DomainValidation;
import model.Equipment;
import model.Inverter;
import model.Metric;
import model.Panel;
import model.Threshold;
import repository.ThresholdRepository;
import service.EquipmentService;
import storage.FileStorage;

public class EquipmentMenu {

    private final Scanner scanner;
    private final EquipmentService equipmentService;
    private final ThresholdRepository thresholdRepository;

    public EquipmentMenu(Scanner scanner, EquipmentService equipmentService,
            ThresholdRepository thresholdRepository) {
        this.scanner = scanner;
        this.equipmentService = equipmentService;
        this.thresholdRepository = thresholdRepository;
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
        String installationId = ask("Installation id");
        boolean status = askBoolean("Equipment status (true/false)");
        String lastMaintenanceDate = ask("Last maintenance date (yyyy-MM-dd)");

        Equipment equipment = askEquipmentType(
                id, installationId, status, lastMaintenanceDate);

        equipmentService.addEquipment(equipment);
        System.out.println("Equipment added successfully!");

        if (askYesNo("Do you want to add a Threshold for this Equipment? (yes/no)")) {
            configureThresholdsForEquipment(id);
        }
    }

    private void configureThresholdsForEquipment(String equipmentId) {
        boolean addMore = true;
        while (addMore) {
            try {
                addThresholdForEquipment(equipmentId);
            } catch (SolarException | IllegalArgumentException | IllegalStateException exception) {
                System.out.println("Threshold error: " + exception.getMessage());
            }
            addMore = askYesNo("Do you want to add another Threshold for this Equipment? (yes/no)");
        }
    }

    private void addThresholdForEquipment(String equipmentId) {
        if (equipmentService.getEquipmentById(equipmentId) == null) {
            throw new IllegalArgumentException("Equipment not found: " + equipmentId);
        }

        String thresholdId = askThresholdId();
        Metric metric = askMetric();
        double minValue = askDouble("Minimum value");
        double maxValue = askDouble("Maximum value");
        boolean active = askBoolean("Active status (true/false)");

        if (active && hasActiveThresholdForMetric(equipmentId, metric)) {
            throw new IllegalArgumentException(
                    "An active threshold already exists for equipment " + equipmentId
                            + " and metric " + metric.name());
        }

        Threshold threshold = new Threshold(thresholdId, equipmentId, metric, minValue, maxValue, active);
        thresholdRepository.addThreshold(threshold);
        System.out.println("Threshold saved: " + threshold.getId());
    }

    private boolean hasActiveThresholdForMetric(String equipmentId, Metric metric) {
        for (Threshold existing : thresholdRepository.getActiveThresholdsByEquipmentId(equipmentId)) {
            if (existing.getMetric() == metric) {
                return true;
            }
        }
        return false;
    }

    private String askThresholdId() {
        while (true) {
            String id = ask("Threshold id (TH-...)");
            if (id.isEmpty()) {
                System.out.println("Threshold ID is required, try again.");
                continue;
            }
            if (thresholdRepository.getThresholdById(id) != null) {
                System.out.println("Threshold ID already exists, try again.");
                continue;
            }
            return id;
        }
    }

    private Metric askMetric() {
        Metric[] metrics = Metric.values();
        System.out.println("Metrics:");
        for (int i = 0; i < metrics.length; i++) {
            System.out.println("  " + (i + 1) + ". " + metrics[i]);
        }
        while (true) {
            String input = ask("Metric number");
            try {
                int index = Integer.parseInt(input) - 1;
                if (index >= 0 && index < metrics.length) {
                    return metrics[index];
                }
            } catch (NumberFormatException exception) {
            }
            System.out.println("Invalid metric number, try again.");
        }
    }

    private boolean askYesNo(String label) {
        while (true) {
            String input = ask(label).toLowerCase();
            if (input.equals("yes") || input.equals("y")) {
                return true;
            }
            if (input.equals("no") || input.equals("n")) {
                return false;
            }
            System.out.println("Please answer yes or no.");
        }
    }

    private Equipment askEquipmentType(String id, String installationId,
                                       boolean status, String lastMaintenanceDate) {
        while (true) {
            System.out.println("Equipment types:");
            System.out.println("  1. Battery");
            System.out.println("  2. Panel");
            System.out.println("  3. Inverter");
            String type = ask("Type number");

            switch (type) {
                case "1":
                    return askBattery(id, installationId, status, lastMaintenanceDate);
                case "2":
                    return askPanel(id, installationId, status, lastMaintenanceDate);
                case "3":
                    return askInverter(id, installationId, status, lastMaintenanceDate);
                default:
                    System.out.println("Invalid type, try again.");
            }
        }
    }

    private Battery askBattery(String id, String installationId,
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

        return new Battery(id, installationId, status, lastMaintenanceDate,
                capacity, normalVoltage, maxChargeCurrent, maxDischargeCurrent,
                depthOfDischarge, cycleCount, maxCycleCount, stateOfHealth, temperature);
    }

    private Panel askPanel(String id, String installationId,
                           boolean status, String lastMaintenanceDate) {
        double ratedPowerW = askDouble("Rated power (W)");
        String panelType = ask("Panel type");
        double voltageVmp = askDouble("Voltage Vmp");
        double currentImp = askDouble("Current Imp");
        double openCircuitVoltage = askDouble("Open circuit voltage");
        double shortCircuitCurrent = askDouble("Short circuit current");
        double efficiency = askDouble("Efficiency");
        double tilt = askDouble("Tilt");

        return new Panel(id, installationId, status, lastMaintenanceDate,
                ratedPowerW, panelType, voltageVmp, currentImp,
                openCircuitVoltage, shortCircuitCurrent, efficiency, tilt);
    }

    private Inverter askInverter(String id, String installationId,
                                 boolean status, String lastMaintenanceDate) {
        String inverterType = ask("Inverter type");
        double ratedPowerKw = askDouble("Rated power (kW)");
        double maxInputVoltage = askDouble("Max input voltage");
        double maxInputCurrent = askDouble("Max input current");
        double outputVoltage = askDouble("Output voltage");
        double efficiency = askDouble("Efficiency");
        double frequencyHz = askDouble("Frequency (Hz)");

        return new Inverter(id, installationId, status, lastMaintenanceDate, inverterType, ratedPowerKw, maxInputVoltage, maxInputCurrent,outputVoltage, efficiency, frequencyHz);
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
        return equipment.getId() + ", Status: " + equipment.isStatus() + ", Last Maintenance Date: " + equipment.getLastMaintenanceDate();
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