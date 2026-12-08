
import repository.*;
import service.*;
import ui.MainMenu;

public class Main {

    public static void main(String[] args) {

        // Create repositories
        InstallationRepository installationRepo
                = new InstallationRepository();

        EquipmentRepository equipmentRepo
                = new EquipmentRepository();

        ReadingRepository readingRepo
                = new ReadingRepository();

        ThresholdRepository thresholdRepo
                = new ThresholdRepository();

        AnomalyRepository anomalyRepo
                = new AnomalyRepository();

        InterventionRepository interventionRepo
                = new InterventionRepository();

        // Create services
        InstallationService installationService
                = new InstallationService(installationRepo);

        EquipmentService equipmentService
                = new EquipmentService(equipmentRepo);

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
