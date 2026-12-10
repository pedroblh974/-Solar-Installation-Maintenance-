package ui;

import exception.DuplicateIdException;
import exception.SolarException;
import model.Anomaly;
import model.Inverter;
import model.Installation;
import model.Metric;
import model.Reading;
import model.Threshold;
import repository.ThresholdRepository;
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
    private final ThresholdRepository thresholdRepository;
    private boolean lastReadingWasNew;

    // Creates a new DemoScenario object.
    public DemoScenario(InstallationService installationService,
            EquipmentService equipmentService,
            ReadingService readingService,
            AnomalyService anomalyService,
            MaintenanceService maintenanceService,
            ThresholdRepository thresholdRepository) {
        this.installationService = installationService;
        this.equipmentService = equipmentService;
        this.readingService = readingService;
        this.anomalyService = anomalyService;
        this.maintenanceService = maintenanceService;
        this.thresholdRepository = thresholdRepository;
    }

    // Runs this menu.
    public void run() {
        System.out.println("\n=== RUNNING DEMO SCENARIO ===");
        try {
            String installationId = "INS-DEMO-1";
            Installation installation;
            try {
                installation = installationService.getInstallationById(installationId);
            } catch (SolarException exception) {
                installation = new Installation(
                        installationId, "Demo Solar Site", 50.0, "Oran");
                installationService.addInstallation(installation);
            }
            installationService.activateInstallation(installationId);

            String equipmentId = "EQ-INV-001";
            Inverter inverter;
            try {
                model.Equipment existingEquipment = equipmentService.getEquipmentById(equipmentId);
                if (!(existingEquipment instanceof Inverter)) {
                    // Handles illegal argument exception.
                    throw new IllegalArgumentException(
                            "Demo equipment ID already belongs to another equipment type.");
                }
                inverter = (Inverter) existingEquipment;
            } catch (SolarException exception) {
                inverter = new Inverter(
                        equipmentId,
                        "Demo inverter",
                        installationId,
                        true,
                        "2026-01-10",
                        "Hybrid",
                        10.0,
                        600.0,
                        25.0,
                        230.0,
                        98.0,
                        50.0,
                        3);
                equipmentService.addEquipment(inverter);
                System.out.println("Registered demo equipment: " + equipmentId);
            }

            String thresholdId = "TH-DEMO-TEMP";
            Threshold threshold = thresholdRepository.find(equipmentId, Metric.TEMPERATURE);
            if (threshold != null
                    && (!threshold.isActive()
                            || threshold.getMinValue() != 30.0
                            || threshold.getMaxValue() != 100.0)) {
                threshold.activate();
                threshold.update(30.0, 100.0);
                thresholdRepository.saveChanges();
            }
            if (threshold == null) {
                threshold = thresholdRepository.getThresholdById(thresholdId);
                if (threshold != null) {
                    int suffix = 2;
                    do {
                        thresholdId = "TH-DEMO-TEMP-" + suffix++;
                        threshold = thresholdRepository.getThresholdById(thresholdId);
                    } while (threshold != null);
                }
                threshold = new Threshold(
                        thresholdId,
                        equipmentId,
                        Metric.TEMPERATURE,
                        30.0,
                        100.0,
                        true);
                thresholdRepository.addThreshold(threshold);
                System.out.println("Registered demo temperature threshold: 30 to 100 °C");
            }

            Reading normalReading = addReading(
                    "RD-DEMO-050",
                    equipmentId,
                    Metric.TEMPERATURE,
                    "50",
                    "2026-12-10T12:00:00");
            if (normalReading != null) {
                System.out.println("Normal reading: " + normalReading);
                printAnomalyResult(normalReading);
            }

            Reading breachReading = addReading(
                    "RD-DEMO-500",
                    equipmentId,
                    Metric.TEMPERATURE,
                    "500",
                    "2026-12-10T12:05:00");
            if (breachReading != null) {
                System.out.println("Breach reading: " + breachReading);
                printAnomalyResult(breachReading);
            }

            for (Anomaly anomaly : anomalyService.getActiveAnomalies()) {
                if (anomaly.getEquipmentId().equals(equipmentId)) {
                    System.out.println("Active demo anomaly: " + anomaly.getId());
                }
            }

            System.out.println("Demo completed. Restart the application to verify persistence.");
        } catch (SolarException | IllegalArgumentException | IllegalStateException exception) {
            System.out.println("Demo error: " + exception.getMessage());
        }
    }

    // Adds a new reading.
    private Reading addReading(String id, String equipmentId, Metric metric,
            String value, String dateTime) {
        for (Reading reading : readingService.getAllReadings()) {
            if (reading.getId().equals(id)) {
                lastReadingWasNew = false;
                System.out.println("Demo reading already exists: " + id);
                return reading;
            }
        }
        try {
            Reading reading = readingService.addReading(
                    id,
                    equipmentId,
                    metric,
                    value,
                    dateTime,
                    "demo",
                    "System");
            lastReadingWasNew = true;
            return reading;
        } catch (DuplicateIdException exception) {
            System.out.println("Demo reading already exists: " + id);
            return null;
        }
    }

    // Shows the result of the anomaly check.
    private void printAnomalyResult(Reading reading) {
        if (lastReadingWasNew) {
            System.out.println(readingService.getLastAnomalyCheckResult());
        } else {
            String result = anomalyService.checkReading(reading.getId());
            if (result == null || result.isEmpty()) {
                System.out.println("Automatic anomaly detection returned no result.");
            } else {
                System.out.println(result);
            }
        }
    }
}
