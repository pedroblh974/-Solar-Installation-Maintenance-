package service;

import exception.DuplicateIdException;
import exception.InvalidAnomalyException;
import exception.InvalidReadingException;
import exception.UnknownAnomalyException;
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
            return "";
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
        if (anomaly == null) {
            throw new InvalidAnomalyException("Anomaly cannot be null");
        }
        if (anomalyRepository.getAnomalyById(anomaly.getId()) != null) {
            throw new DuplicateIdException(anomaly.getId());
        }
        anomalyRepository.addAnomaly(anomaly);
    }

    public Anomaly getAnomalyById(String id) {
        Anomaly anomaly = anomalyRepository.getAnomalyById(id);
        if (anomaly == null) {
            throw new UnknownAnomalyException(id);
        }
        return anomaly;
    }

    public void closeAnomaly(String id, String closureDate) {
        Anomaly anomaly = getAnomalyById(id);
        anomaly.close(closureDate);
    }

    public ArrayList<Anomaly> getActiveAnomalies() {
        return anomalyRepository.getActive();
    }

    public ArrayList<Anomaly> getAllAnomalys() {
        return anomalyRepository.getAllAnomalys();
    }
}
