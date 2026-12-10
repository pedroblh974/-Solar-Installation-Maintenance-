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

//Creates a new AnomalyService object.
    public AnomalyService(AnomalyRepository anomalyRepository,
            ThresholdRepository thresholdRepository,
            ReadingRepository readingRepository,
            EquipmentRepository equipmentRepository) {
        this.anomalyRepository = anomalyRepository;
        this.thresholdRepository = thresholdRepository;
        this.readingRepository = readingRepository;
        this.equipmentRepository = equipmentRepository;
    }

//Checks a reading against its limits.
    public String checkReading(String readingId) {
        Reading reading = readingRepository.getReadingById(readingId);
        if (reading == null) {
//Handles invalid reading exception.
            throw new InvalidReadingException("Unknown reading id: " + readingId);
        }

        Equipment equipment = equipmentRepository.getEquipmentById(reading.getEquipmentId());
        if (equipment == null) {
//Handles unknown equipment exception.
            throw new UnknownEquipmentException(reading.getEquipmentId());
        }

        Threshold threshold = null;
        for (Threshold candidate
                : thresholdRepository.getActiveThresholdsByEquipmentId(equipment.getId())) {
            if (candidate.getMetric() == reading.getMetric()) {
                threshold = candidate;
                break;
            }
        }
        if (threshold == null) {
            return "No matching active Threshold found. No anomaly created.";
        }
        if (!threshold.isExceeded(reading.getValue())) {
            return "Threshold not exceeded. No anomaly created.";
        }

        Anomaly existing = anomalyRepository.findActive(equipment.getId(), threshold.getId());
        if (existing != null) {
            return "Threshold exceeded, but an active anomaly already exists. No duplicate was created.\n"
                    + "Existing anomaly ID: " + existing.getId();
        }

        String description = reading.getMetric() + " = " + reading.getValue() + " "
                + reading.getUnit() + " (" + threshold.toString() + ")";

        Anomaly anomaly = new Anomaly(anomalyRepository.nextId(), equipment.getId(), reading.getId(),
                threshold.getId(), description, reading.getDateTime().substring(0, 10));

        anomalyRepository.addAnomaly(anomaly);
        equipment.setStatus(false);
        equipmentRepository.saveChanges();
        return "WARNING: Threshold exceeded!\n"
                + "Automatic anomaly created successfully.\n"
                + "Anomaly ID: " + anomaly.getId() + "\n"
                + "Equipment ID: " + equipment.getId() + "\n"
                + "Metric: " + reading.getMetric().name() + "\n"
                + "Reading value: " + reading.getValue() + " " + reading.getUnit() + "\n"
                + "Threshold: minimum=" + threshold.getMinValue()
                + ", maximum=" + threshold.getMaxValue() + " " + threshold.getUnit();
    }



//Adds a new anomaly.
    public void addAnomaly(Anomaly anomaly) {
        if (anomaly == null) {
//Handles invalid anomaly exception.
            throw new InvalidAnomalyException("Anomaly cannot be null");
        }
        if (anomalyRepository.getAnomalyById(anomaly.getId()) != null) {
//Handles duplicate id exception.
            throw new DuplicateIdException(anomaly.getId());
        }
        anomalyRepository.addAnomaly(anomaly);
    }

//Gets the values stored in this object.
    public Anomaly getAnomalyById(String id) {
        Anomaly anomaly = anomalyRepository.getAnomalyById(id);
        if (anomaly == null) {
//Handles unknown anomaly exception.
            throw new UnknownAnomalyException(id);
        }
        return anomaly;
    }

//Handles close anomaly.
    public void closeAnomaly(String id, String closureDate) {
        Anomaly anomaly = getAnomalyById(id);
        anomaly.close(closureDate);
        anomalyRepository.saveChanges();
    }

    public ArrayList<Anomaly> getActiveAnomalies() {
        return anomalyRepository.getActive();
    }

    public ArrayList<Anomaly> getAllAnomalys() {
        return anomalyRepository.getAllAnomalys();
    }
}
