package service;

import java.util.ArrayList;
import exception.DuplicateIdException;
import exception.InvalidReadingException;
import exception.SolarException;
import exception.UnknownEquipmentException;
import model.Metric;
import model.Reading;
import model.Threshold;
import repository.EquipmentRepository;
import repository.ReadingRepository;
import repository.ThresholdRepository;
import service.AnomalyService;

public class ReadingService {
    private ReadingRepository readingRepository;
    private ThresholdRepository thresholdRepository;
    private EquipmentRepository equipmentRepository;
    private AnomalyService AnomalyService;
    private String lastAnomalyCheckResult = "";

    public ReadingService(ReadingRepository readingRepository, ThresholdRepository thresholdRepository,EquipmentRepository equipmentRepository,AnomalyService anomalyService) {
    this.readingRepository = readingRepository;
    this.thresholdRepository = thresholdRepository;
    this.equipmentRepository = equipmentRepository;
    this.AnomalyService = anomalyService;
}

    
    public Reading addReading(String id, String equipmentId, Metric metric, String valueText,
                              String dateTime, String operator) {
        return addReading(id, equipmentId, metric, valueText, dateTime, "", operator);
    }

    public Reading addReading(String id, String equipmentId, Metric metric, String valueText,
                              String dateTime, String source, String operator) {
        requireEquipmentExists(equipmentId);

        Reading reading;
        try {
            reading = Reading.of(id, equipmentId, metric, valueText, dateTime, source, operator);
        } catch (IllegalArgumentException exception) {
            throw new InvalidReadingException(exception.getMessage());
        }

        if (readingRepository.getReadingById(reading.getId()) != null) {
            throw new DuplicateIdException(reading.getId());
        }

        readingRepository.addReading(reading);
        try {
            lastAnomalyCheckResult = AnomalyService.checkReading(reading.getId());
        } catch (SolarException | IllegalArgumentException | IllegalStateException exception) {
            lastAnomalyCheckResult = "Reading saved, but automatic anomaly detection failed: " + exception.getMessage();
        }
        return reading;
    }

    public String getLastAnomalyCheckResult() {
        return lastAnomalyCheckResult;
    }

    public Reading getReadingById(String id) {
        Reading reading = readingRepository.getReadingById(id);
        if (reading == null) {
            throw new InvalidReadingException("Unknown reading id: " + id);
        }
        return reading;
    }

    public ArrayList<Reading> getAllReadings() {
        return readingRepository.getAllReadings();
    }

    public ArrayList<Reading> getReadingsByEquipment(String equipmentId) {
        requireEquipmentExists(equipmentId);
        return readingRepository.getReadingsByEquipmentId(equipmentId);
    }

    public ArrayList<Reading> getReadingsByEquipmentAndMetric(String equipmentId, Metric metric) {
        requireEquipmentExists(equipmentId);
        return readingRepository.getReadingsByEquipmentIdAndMetric(equipmentId, metric);
    }

    
    public ArrayList<Threshold> getTriggeredThresholds(Reading reading) {
        ArrayList<Threshold> triggered = new ArrayList<>();
        for (Threshold threshold
                : thresholdRepository.getActiveThresholdsByEquipmentId(reading.getEquipmentId())) {
            if (threshold.getMetric() == reading.getMetric()
                    && threshold.isExceeded(reading.getValue())) {
                triggered.add(threshold);
            }
        }
        return triggered;
    }

    public void removeReading(String id) {
        getReadingById(id);
        readingRepository.removeReadingById(id);
    }

    private void requireEquipmentExists(String equipmentId) {
        if (equipmentId == null || equipmentRepository.getEquipmentById(equipmentId) == null) {
            throw new UnknownEquipmentException(equipmentId);
        }
    }
}
