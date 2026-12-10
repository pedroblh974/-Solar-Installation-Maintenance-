package ui;

import exception.SolarException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.function.UnaryOperator;
import model.DomainValidation;
import model.Intervention;
import service.AnomalyService;
import service.MaintenanceService;

public class MaintenanceMenu {

    private final Scanner scanner;
    private final MaintenanceService maintenanceService;
    private final AnomalyService anomalyService;

    // Creates a new MaintenanceMenu object.
    public MaintenanceMenu(Scanner scanner, MaintenanceService maintenanceService, AnomalyService anomalyService) {
        this.scanner = scanner;
        this.maintenanceService = maintenanceService;
        this.anomalyService = anomalyService;
    }

    // Runs this menu.
    public void run() {
        boolean back = false;
        while (!back) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addIntervention();
                        break;
                    case "2":
                        printInterventions(maintenanceService.getAllInterventions());
                        break;
                    case "3":
                        recordReport();
                        break;
                    case "4":
                        closeAnomaly();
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

    // Shows the menu options.
    private void printMenu() {
        System.out.println();
        System.out.println("=== Maintenance ===");
        System.out.println("1. Add an intervention for an anomaly");
        System.out.println("2. List interventions");
        System.out.println("3. Record an intervention report");
        System.out.println("4. Close an anomaly");
        System.out.println("0. Back");
        System.out.print("Your choice: ");
    }

    // Adds a new intervention.
    private void addIntervention() {
        String id = askValid("Intervention id (INT-...)", DomainValidation::requireInterventionId);
        String anomalyId = askValid("Anomaly id (AN-...)", DomainValidation::requireAnomalyId);
        String technician = askValid("Technician",
                value -> DomainValidation.requireText(value, "Technician"));
        String startDate = askDate("Start date");

        maintenanceService.addIntervention(
                // Handles intervention.
                new Intervention(id, anomalyId, technician, startDate));
        System.out.println("Intervention added.");
    }

    // Shows the interventions.
    private void printInterventions(ArrayList<Intervention> interventions) {
        if (interventions.isEmpty()) {
            System.out.println("No interventions found.");
            return;
        }
        for (Intervention intervention : interventions) {
            System.out.println(intervention);
        }
    }

    // Handles record report.
    private void recordReport() {
        String id = askValid("Intervention id (INT-...)", DomainValidation::requireInterventionId);
        Intervention intervention = maintenanceService.getInterventionById(id);

        String type = askValid("Type (repair/replacement)", value -> {
            if (!Intervention.isValidType(value)) {
                // Handles illegal argument exception.
                throw new IllegalArgumentException("Invalid intervention type: " + value);
            }
            return value;
        });
        String description = ask("Description");
        String parts = ask("Parts replaced");
        String cost = askValid("Cost", value -> {
            DomainValidation.requireNumber(value, "Cost");
            return value;
        });
        String endDate = askDate("End date");

        intervention.setReport(type, description, parts, cost, endDate);
        maintenanceService.saveChanges();
        System.out.println("Report saved.");
    }

    // Handles close anomaly.
    private void closeAnomaly() {
        String anomalyId = askValid("Anomaly id (AN-...)", DomainValidation::requireAnomalyId);
        String closureDate = askDate("Closure date");
        anomalyService.closeAnomaly(anomalyId, closureDate);
        System.out.println("Anomaly closed.");
    }

    // Asks the user to enter a value.
    private String ask(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    // Asks the user to enter a date.
    private String askDate(String label) {
        // Asks the user for a valid value.
        return askValid(label + " (yyyy-MM-dd)",
                value -> DomainValidation.requireDate(value, label));
    }

    // Repeats the question until the validator accepts the input.
    private String askValid(String label, UnaryOperator<String> validator) {
        while (true) {
            String input = ask(label);
            try {
                return validator.apply(input);
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage() + ", try again.");
            }
        }
    }
}
