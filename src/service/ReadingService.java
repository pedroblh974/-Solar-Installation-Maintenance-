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

//Creates a new ReadingService object.
    public ReadingService(ReadingRepository readingRepository, ThresholdRepository thresholdRepository,EquipmentRepository equipmentRepository,AnomalyService anomalyService) {
    this.readingRepository = readingRepository;
    this.thresholdRepository = thresholdRepository;
    this.equipmentRepository = equipmentRepository;
    this.AnomalyService = anomalyService;
}

    
//Adds a new reading.
    public Reading addReading(String id, String equipmentId, Metric metric, String valueText,
                              String dateTime, String operator) {
//Adds a new reading.
        return addReading(id, equipmentId, metric, valueText, dateTime, "", operator);
    }

//Adds a new reading.
    public Reading addReading(String id, String equipmentId, Metric metric, String valueText,
                              String dateTime, String source, String operator) {
        requireEquipmentExists(equipmentId);

        Reading reading;
        try {
            reading = Reading.of(id, equipmentId, metric, valueText, dateTime, source, operator);
        } catch (IllegalArgumentException exception) {
//Handles invalid reading exception.
            throw new InvalidReadingException(exception.getMessage());
        }

        if (readingRepository.getReadingById(reading.getId()) != null) {
//Handles duplicate id exception.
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

//Gets the values stored in this object.
    public String getLastAnomalyCheckResult() {
        return lastAnomalyCheckResult;
    }

    public Reading getReadingById(String id) {
        Reading reading = readingRepository.getReadingById(id);
        if (reading == null) {
//Handles invalid reading exception.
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

//Removes a reading.
    public void removeReading(String id) {
        getReadingById(id);
        readingRepository.removeReadingById(id);
    }

//Checks that the equipment exists.
    private void requireEquipmentExists(String equipmentId) {
        if (equipmentId == null || equipmentRepository.getEquipmentById(equipmentId) == null) {
//Handles unknown equipment exception.
            throw new UnknownEquipmentException(equipmentId);
        }
    }
}
