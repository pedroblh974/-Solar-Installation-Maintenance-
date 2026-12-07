package service;

import exception.InvalidReadingException;
import exception.UnknownEquipmentException;
import java.util.ArrayList;
import model.Anomaly;
import model.Equipment;
import model.Reading;
import model.Threshold;
import repository.AnomalyRepository;
import repository.EquipmentRepository;
import repository.ReadingRepository;
import repository.ThresholdRepository;

public class AnomalyService {

    private final AnomalyRepository anomalyRepository;
    private final ThresholdRepository thresholdRepository;
    private final ReadingRepository readingRepository;
    private final EquipmentRepository equipmentRepository;

    public AnomalyService(AnomalyRepository anomalyRepository,
                          ThresholdRepository thresholdRepository,
                          ReadingRepository readingRepository,
                          EquipmentRepository equipmentRepository) {
        this.anomalyRepository = anomalyRepository;
        this.thresholdRepository = thresholdRepository;
        this.readingRepository = readingRepository;
        this.equipmentRepository = equipmentRepository;
    }

    public String checkReading(String readingId) {
        Reading reading = readingRepository.getReadingById(readingId);
        if (reading == null) {
            throw new InvalidReadingException("Unknown reading id: " + readingId);
        }

        Equipment equipment = equipmentRepository.getEquipmentById(reading.getEquipmentId());
        if (equipment == null) {
            throw new UnknownEquipmentException(reading.getEquipmentId());
        }

        Threshold threshold = thresholdRepository.find(equipment.getId(), reading.getMetric());
        if (threshold == null || !threshold.isExceeded(reading.getValue())) {
            return ""; // No rule for this metric, or the value is within limits
        }

        if (anomalyRepository.findActive(equipment.getId()) != null) {
            return "Threshold breached, but an anomaly is already active: no duplicate.";
        }

        String description = reading.getMetric() + " = " + reading.getValue() + " "
                + reading.getUnit() + " (" + threshold.toString() + ")";

        Anomaly anomaly = new Anomaly(
                anomalyRepository.nextId(),
                equipment.getId(),
                reading.getId(),
                threshold.getId(),
                description,
                threshold.getSeverity(),
                reading.getDateTime(),
                null,
                Anomaly.status_active
        );

        anomalyRepository.addAnomaly(anomaly);
        equipment.setStatus(false);
        return "THRESHOLD BREACHED -> " + anomaly;
    }

    public void addAnomaly(Anomaly anomaly) {
        anomalyRepository.addAnomaly(anomaly);
    }

    public Anomaly getAnomalyById(String id) {
        return anomalyRepository.getAnomalyById(id);
    }

    public ArrayList<Anomaly> getAllAnomalys() {
        return anomalyRepository.getAllAnomalys();
    }
}
