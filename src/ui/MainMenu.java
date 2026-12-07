package ui;

import java.util.Scanner;
import service.AnomalyService;
import service.EquipmentService;
import service.InstallationService;
import service.MaintenanceService;
import service.ReadingService;

public class MainMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final InstallationService installationService;
    private final EquipmentService equipmentService;
    private final ReadingService readingService;
    private final AnomalyService anomalyService;
    private final MaintenanceService maintenanceService;

    public MainMenu(InstallationService installationService,
                    EquipmentService equipmentService,
                    ReadingService readingService,
                    AnomalyService anomalyService,
                    MaintenanceService maintenanceService) {
        this.installationService = installationService;
        this.equipmentService = equipmentService;
        this.readingService = readingService;
        this.anomalyService = anomalyService;
        this.maintenanceService = maintenanceService;
    }

    public void start() {
        InstallationMenu installationMenu = new InstallationMenu(scanner, installationService);
        AnomalyMenu anomalyMenu = new AnomalyMenu(scanner, anomalyService);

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
                    installationMenu.show();
                    break;
                case "2":
                    System.out.println("EquipmentMenu not wired yet.");
                    break;
                case "3":
                    System.out.println("ReadingMenu not wired yet.");
                    break;
                case "4":
                    anomalyMenu.show();
                    break;
                case "5":
                    System.out.println("MaintenanceMenu not wired yet.");
                    break;
                case "6":
                    new DemoScenario(
                            installationService,
                            equipmentService,
                            readingService,
                            anomalyService,
                            maintenanceService
                    ).run();
                    break;
                case "0":
                    System.out.println("Goodbye.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
