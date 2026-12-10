package ui;

import exception.SolarException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

import model.DomainValidation;
import model.Metric;
import model.Reading;
import service.ReadingService;

public class ReadingMenu {

    private final Scanner scanner;
    private final ReadingService readingService;

//Creates a new ReadingMenu object.
    public ReadingMenu(Scanner scanner, ReadingService readingService) {
        this.scanner = scanner;
        this.readingService = readingService;
    }

//Runs this menu.
    public void run() {
        boolean back = false;
        while (!back) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addReading();
                        break;
                    case "2":
                        printReadings(readingService.getAllReadings());
                        break;
                    case "3":
                        findReadingById();
                        break;
                    case "4":
                        listByEquipment();
                        break;
                    case "5":
                        listByEquipmentAndMetric();
                        break;
                    case "6":
                        removeReading();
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

//Shows the menu options.
    private void printMenu() {
        System.out.println();
        System.out.println("=== Readings ===");
        System.out.println("1. Add a reading");
        System.out.println("2. List all readings");
        System.out.println("3. Find a reading by id");
        System.out.println("4. List readings of an equipment");
        System.out.println("5. List readings of an equipment for a metric");
        System.out.println("6. Remove a reading");
        System.out.println("0. Back");
        System.out.print("Your choice: ");
    }

//Adds a new reading.
    private void addReading() {
        String id = askReadingId();
        String equipmentId = askEquipmentId();
        Metric metric = askMetric();
        String value = ask("Value (" + metric.getUnit() + ")");
        String dateTime = ask("Date and time (yyyy-MM-ddTHH:mm:ss, empty = now)");
        if (dateTime.isEmpty()) {
            dateTime = LocalDateTime.now().withNano(0).toString();
        }
        String source = ask("Source (sensor, manual, ...)");
        String operator = ask("Operator (optional)");
        Reading reading = readingService.addReading(
                id, equipmentId, metric, value, dateTime, source, operator);
        System.out.println("Reading saved successfully.");
        String anomalyResult = readingService.getLastAnomalyCheckResult();
        if (anomalyResult == null || anomalyResult.isEmpty()) {
            System.out.println("Automatic anomaly detection did not return a result.");
        } else {
            System.out.println(anomalyResult);
        }
    }

//Finds or returns  reading by id.
    private void findReadingById() {
        String id = ask("Reading id");
        System.out.println(readingService.getReadingById(id));
    }

//Handles list by equipment.
    private void listByEquipment() {
        String equipmentId = ask("Equipment id (EQ-...)");
        printReadings(readingService.getReadingsByEquipment(equipmentId));
    }

//Handles list by equipment and metric.
    private void listByEquipmentAndMetric() {
        String equipmentId = ask("Equipment id (EQ-...)");
        Metric metric = askMetric();
        printReadings(readingService.getReadingsByEquipmentAndMetric(equipmentId, metric));
    }

//Removes a reading.
    private void removeReading() {
        String id = ask("Reading id");
        readingService.removeReading(id);
        System.out.println("Reading removed.");
    }

//Shows the readings.
    private void printReadings(ArrayList<Reading> readings) {
        if (readings.isEmpty()) {
            System.out.println("No readings found.");
            return;
        }
        for (Reading reading : readings) {
            System.out.println(reading);
        }
    }

//Asks the user for  metric.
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

//Asks the user to enter a value.
    private String ask(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }
//Asks the user for  reading id.
    private String askReadingId() {
    while (true) {
        String id = ask("Reading id (RD-...)");
        if (!model.DomainValidation.isValidReadingId(id)) {
            System.out.println("Invalid reading id (expected format RD-xxx), try again.");
            continue;
        }
        if (readingService.getAllReadings().stream()
                .anyMatch(r -> r.getId().equals(id))) {
            System.out.println("Reading id already exists, try again.");
            continue;
        }
        return id;
    }
}
//Asks the user for  equipment id.
private String askEquipmentId() {
    while (true) {
        String id = ask("Equipment id (EQ-...)");
        if (!DomainValidation.isValidEquipmentId(id)) {
            System.out.println("Invalid equipment id (expected format EQ-xxx), try again.");
            continue;
        }
        try {
            readingService.getReadingsByEquipment(id);
        } catch (SolarException exception) {
            System.out.println("Equipment not found, try again.");
            continue;
        }
        return id;
    }
}
}
