package ui;

import exception.SolarException;
import java.util.List;
import java.util.Scanner;
import model.Anomaly;
import model.Intervention;
import service.AnomalyService;
import service.MaintenanceService;

public class MaintenanceMenu {

    private final Scanner scanner;
    private final MaintenanceService maintenanceService;
    private final AnomalyService anomalyService;

    public MaintenanceMenu(Scanner scanner,
                           MaintenanceService maintenanceService,
                           AnomalyService anomalyService) {
        this.scanner = scanner;
        this.maintenanceService = maintenanceService;
        this.anomalyService = anomalyService;
    }

    public void show() {
        while (true) {
            System.out.println("\n--- MAINTENANCE ---");
            System.out.println("1. Add intervention for anomaly");
            System.out.println("2. List interventions");
            System.out.println("3. Record intervention report");
            System.out.println("4. Close anomaly");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addIntervention();
                        break;
                    case "2":
                        listInterventions();
                        break;
                    case "3":
                        recordReport();
                        break;
                    case "4":
                        closeAnomaly();
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SolarException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addIntervention() {
        System.out.print("Intervention ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Anomaly ID: ");
        String anomalyId = scanner.nextLine().trim();
        Anomaly anomaly = anomalyService.getAnomalyById(anomalyId);

        System.out.print("Technician: ");
        String technician = scanner.nextLine().trim();
        System.out.print("Start date (yyyy-MM-dd): ");
        String startDate = scanner.nextLine().trim();

        Intervention intervention = new Intervention(id, anomaly, technician, startDate);
        maintenanceService.addIntervention(intervention);
        System.out.println("Intervention added.");
    }

    private void listInterventions() {
        List<Intervention> list = maintenanceService.getAllInterventions();
        if (list.isEmpty()) {
            System.out.println("No interventions found.");
            return;
        }
        for (Intervention i : list) {
            System.out.println(i);
        }
    }

    private void recordReport() {
        System.out.print("Intervention ID: ");
        String id = scanner.nextLine().trim();
        Intervention intervention = maintenanceService.getInterventionById(id);

        System.out.print("Type (repair/replacement): ");
        String type = scanner.nextLine().trim();
        if (!Intervention.isValidType(type)) {
            throw new IllegalArgumentException("Invalid intervention type: " + type);
        }

        System.out.print("Description: ");
        String description = scanner.nextLine().trim();
        System.out.print("Parts replaced: ");
        String parts = scanner.nextLine().trim();
        System.out.print("Cost: ");
        String cost = scanner.nextLine().trim();
        System.out.print("End date (yyyy-MM-dd): ");
        String endDate = scanner.nextLine().trim();

        intervention.setReport(type, description, parts, cost, endDate);
        System.out.println("Report saved.");
    }

    private void closeAnomaly() {
        System.out.print("Anomaly ID: ");
        String anomalyId = scanner.nextLine().trim();
        System.out.print("Closure date (yyyy-MM-dd): ");
        String closureDate = scanner.nextLine().trim();
        anomalyService.closeAnomaly(anomalyId, closureDate);
        System.out.println("Anomaly closed.");
    }
}
