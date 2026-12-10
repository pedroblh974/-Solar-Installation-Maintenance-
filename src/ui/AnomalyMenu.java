package ui;

import exception.SolarException;
import java.util.ArrayList;
import java.util.Scanner;
import model.Anomaly;
import service.AnomalyService;

public class AnomalyMenu {

    private final Scanner scanner;
    private final AnomalyService anomalyService;

    public AnomalyMenu(Scanner scanner, AnomalyService anomalyService) {
        this.scanner = scanner;
        this.anomalyService = anomalyService;
    }

    public void show() {
        while (true) {
            System.out.println("\n--- ANOMALIES ---");
            System.out.println("1. Check reading for anomaly");
            System.out.println("2. List active anomalies");
            System.out.println("3. List all anomalies");
            System.out.println("4. Close anomaly");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        checkReading();
                        break;
                    case "2":
                        printList(anomalyService.getActiveAnomalies());
                        break;
                    case "3":
                        printList(anomalyService.getAllAnomalys());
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

    private void checkReading() {
        System.out.print("Reading ID (RD-...): ");
        String readingId = scanner.nextLine().trim();
        String result = anomalyService.checkReading(readingId);
        if (result == null || result.isEmpty()) {
            System.out.println("No anomaly triggered.");
        } else {
            System.out.println(result);
        }
    }

    private void closeAnomaly() {
        System.out.print("Anomaly ID (AN-...): ");
        String id = scanner.nextLine().trim();
        System.out.print("Closure date (yyyy-MM-dd): ");
        String date = scanner.nextLine().trim();
        anomalyService.closeAnomaly(id, date);
        System.out.println("Anomaly closed.");
    }

    private void printList(ArrayList<Anomaly> anomalies) {
        if (anomalies.isEmpty()) {
            System.out.println("No anomalies found.");
            return;
        }
        for (Anomaly a : anomalies) {
            System.out.println(a);
        }
    }
}
