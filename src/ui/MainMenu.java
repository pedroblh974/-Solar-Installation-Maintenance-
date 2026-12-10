package ui;

import java.util.Scanner;
import repository.ThresholdRepository;
import service.AnomalyService;
import service.EquipmentService;
import service.InstallationService;
import service.MaintenanceService;
import service.ReadingService;

public class MainMenu {

    private final Scanner scanner;
    private final InstallationService installationService;
    private final EquipmentService equipmentService;
    private final ReadingService readingService;
    private final AnomalyService anomalyService;
    private final MaintenanceService maintenanceService;
    private final ThresholdRepository thresholdRepository;

    // Creates a new MainMenu object.
    public MainMenu(InstallationService installationService, EquipmentService equipmentService,
            ReadingService readingService, AnomalyService anomalyService, MaintenanceService maintenanceService,
            ThresholdRepository thresholdRepository) {

        scanner = new Scanner(System.in);
        this.installationService = installationService;
        this.equipmentService = equipmentService;
        this.readingService = readingService;
        this.anomalyService = anomalyService;
        this.maintenanceService = maintenanceService;
        this.thresholdRepository = thresholdRepository;
    }

    // Starts the main menu.
    public void start() {

        ReadingMenu readingMenu = new ReadingMenu(scanner, readingService);
        AnomalyMenu anomalyMenu = new AnomalyMenu(scanner, anomalyService);

        MaintenanceMenu maintenanceMenu = new MaintenanceMenu(
                scanner, maintenanceService, anomalyService);

        while (true) {

            System.out.println("\n=== SOLAR MAINTENANCE SYSTEM ===");
            System.out.println("1. Installations");
            System.out.println("2. Equipment");
            System.out.println("3. Readings");
            System.out.println("4. Anomalies");
            System.out.println("5. Maintenance");
            System.out.println("6. Run Demo Scenario");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    // Handles installation menu.
                    new InstallationMenu(scanner, installationService).run();
                    break;
                case "2":
                    // Handles equipment menu.
                    new EquipmentMenu(scanner, equipmentService, thresholdRepository).run();
                    break;

                case "3":
                    readingMenu.run();
                    break;

                case "4":
                    anomalyMenu.run();
                    break;

                case "5":
                    maintenanceMenu.run();
                    break;
                case "6":
                    // Handles demo scenario.
                    new DemoScenario(
                            installationService,
                            equipmentService,
                            readingService,
                            anomalyService,
                            maintenanceService, thresholdRepository).run();
                    break;

                case "0":
                    System.out.println("ADIOS.");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
