import java.nio.file.Path;
import repository.*;
import service.*;
import ui.MainMenu;

public class Main {

//Starts the program.
    public static void main(String[] args) {
        Path dataDirectory = args.length > 0 ? Path.of(args[0]) : Path.of("data");

        InstallationRepository installationRepo = new InstallationRepository(dataDirectory);
        EquipmentRepository equipmentRepo = new EquipmentRepository(dataDirectory);
        ReadingRepository readingRepo = new ReadingRepository(dataDirectory);
        ThresholdRepository thresholdRepo = new ThresholdRepository(dataDirectory);
        AnomalyRepository anomalyRepo = new AnomalyRepository(dataDirectory);
        InterventionRepository interventionRepo = new InterventionRepository(dataDirectory);

        InstallationService installationService = new InstallationService(installationRepo);
        EquipmentService equipmentService = new EquipmentService(equipmentRepo);

        AnomalyService anomalyService = new AnomalyService(
                anomalyRepo, thresholdRepo, readingRepo, equipmentRepo);

        ReadingService readingService = new ReadingService(
                readingRepo, thresholdRepo, equipmentRepo, anomalyService);

        MaintenanceService maintenanceService = new MaintenanceService(interventionRepo);

        MainMenu mainMenu = new MainMenu(
                installationService,
                equipmentService,
                readingService,
                anomalyService,
                maintenanceService ,
                thresholdRepo);
        mainMenu.start();
    }
}