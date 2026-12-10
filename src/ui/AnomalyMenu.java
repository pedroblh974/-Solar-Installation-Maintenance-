package ui;

import exception.SolarException;
import java.util.ArrayList;
import java.util.Scanner;

import model.Anomaly;
import model.DomainValidation;
import service.AnomalyService;

public class AnomalyMenu {

    private final Scanner scanner;
    private final AnomalyService anomalyService;

    public AnomalyMenu(Scanner scanner, AnomalyService anomalyService) {
        this.scanner = scanner;
        this.anomalyService = anomalyService;
    }

    public void run() {
        boolean back = false;
        while (!back) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        checkReading();
                        break;
                    case "2":
                        printAnomalies(anomalyService.getActiveAnomalies());
                        break;
                    case "3":
                        printAnomalies(anomalyService.getAllAnomalys());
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
        System.out.println("=== Anomalies ===");
        System.out.println("1. Check a reading for anomaly");
        System.out.println("2. List active anomalies");
        System.out.println("3. List all anomalies");
        System.out.println("0. Back");
        System.out.print("Your choice: ");
    }

    private void checkReading() {
        String readingId = askReadingId();
        String result = anomalyService.checkReading(readingId);
        if (result == null || result.isEmpty()) {
            System.out.println("No anomaly triggered.");
        } else {
            System.out.println(result);
        }
    }

    private void printAnomalies(ArrayList<Anomaly> anomalies) {
        if (anomalies.isEmpty()) {
            System.out.println("No anomalies found.");
            return;
        }
        for (Anomaly anomaly : anomalies) {
            System.out.println(anomaly);
        }
    }

    private String ask(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    private String askReadingId() {
        while (true) {
            String input = ask("Reading id (RD-...)");
            try {
                return DomainValidation.requireReadingId(input);
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage() + ", try again.");
            }
        }
    }
}