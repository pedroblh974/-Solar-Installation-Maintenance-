package ui;

import exception.SolarException;
import model.Installation;
import service.AnomalyService;
import service.EquipmentService;



import service.InstallationService;
import service.MaintenanceService;
import service.ReadingService;

public class DemoScenario {

    private final InstallationService installationService;
    private final EquipmentService equipmentService;
    private final ReadingService readingService;
    private final AnomalyService anomalyService;
    private final MaintenanceService maintenanceService;

    public DemoScenario(InstallationService installationService,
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

    public void run() {
        System.out.println("\n=== RUNNING DEMO SCENARIO ===");
        try {
            Installation inst = new Installation("INS-DEMO-1", "Site Alpha", 50.0, "Oran");
            installationService.addInstallation(inst);
            installationService.activateInstallation("INS-DEMO-1");
            System.out.println("Demo setup completed. Add equipment/thresholds/readings as your classes are ready.");
        } catch (SolarException | IllegalArgumentException e) {
            System.out.println("Demo error: " + e.getMessage());
        }
    }
}
