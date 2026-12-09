
import java.nio.file.Path;

import repository.*;
import service.*;
import ui.MainMenu;

public class Main {

    public static void main(String[] args) {
        Path dataDirectory = args.length > 0 ? Path.of(args[0]) : Path.of("data");

        InstallationRepository installationRepo
                = new InstallationRepository(dataDirectory);

        EquipmentRepository equipmentRepo
                = new EquipmentRepository(dataDirectory);

        ReadingRepository readingRepo
                = new ReadingRepository(dataDirectory);

        ThresholdRepository thresholdRepo
                = new ThresholdRepository(dataDirectory);

        AnomalyRepository anomalyRepo
                = new AnomalyRepository(dataDirectory);

        InterventionRepository interventionRepo
                = new InterventionRepository(dataDirectory);

        // Create services
        InstallationService installationService
                = new InstallationService(installationRepo);

        EquipmentService equipmentService = new EquipmentService(equipmentRepo);

        ReadingService readingService
                = new ReadingService(
                        readingRepo,
                        thresholdRepo,
                        equipmentRepo
                );

        AnomalyService anomalyService
                = new AnomalyService(
                        anomalyRepo,
                        thresholdRepo,
                        readingRepo,
                        equipmentRepo
                );

        MaintenanceService maintenanceService
                = new MaintenanceService(interventionRepo);

        // Start the application
        MainMenu mainMenu = new MainMenu(
                installationService,
                equipmentService,
                readingService,
                anomalyService,
                maintenanceService
        );

        mainMenu.start();
    }
}
