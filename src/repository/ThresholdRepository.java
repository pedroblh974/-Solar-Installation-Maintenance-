package repository;

import java.nio.file.Path;
import java.util.ArrayList;
import exception.DuplicateIdException;
import model.Metric;
import model.Threshold;
import storage.FileStorage;

public class ThresholdRepository {

    private static final String FILE_NAME = "thresholds.txt";
    private final ArrayList<Threshold> thresholds = new ArrayList<>();
    private final FileStorage storage;

    // Creates a new ThresholdRepository object.
    public ThresholdRepository() {
        storage = null;
    }

    // Creates a new ThresholdRepository object.
    public ThresholdRepository(Path dataDirectory) {
        storage = new FileStorage(dataDirectory);
        for (ArrayList<String> fields : storage.readRecords(FILE_NAME)) {
            FileStorage.requireFieldCount(fields, 6, FILE_NAME);
            try {
                thresholds.add(new Threshold(fields.get(0), fields.get(1),
                        Metric.valueOf(fields.get(2)),
                        FileStorage.parseDouble(fields.get(3), "minimum threshold", FILE_NAME),
                        FileStorage.parseDouble(fields.get(4), "maximum threshold", FILE_NAME),
                        FileStorage.parseBoolean(fields.get(5), "active status", FILE_NAME)));
            } catch (IllegalArgumentException exception) {
                // Handles illegal state exception.
                throw new IllegalStateException("Invalid threshold record in " + FILE_NAME,
                        exception);
            }
        }
    }

    // Adds threshold.
    public void addThreshold(Threshold threshold) {
        if (getThresholdById(threshold.getId()) != null) {
            // Handles duplicate id exception.
            throw new DuplicateIdException(threshold.getId());
        }
        thresholds.add(threshold);
        try {
            saveChanges();
        } catch (RuntimeException exception) {
            thresholds.remove(threshold);
            throw exception;
        }
    }

    // Gets the values stored in this object.
    public Threshold getThresholdById(String id) {
        for (Threshold threshold : thresholds) {
            if (threshold.getId().equals(id)) {
                return threshold;
            }
        }
        return null;
    }

    public ArrayList<Threshold> getAllThresholds() {
        return thresholds;
    }

    public ArrayList<Threshold> getThresholdsByEquipmentId(String equipmentId) {
        ArrayList<Threshold> result = new ArrayList<>();
        for (Threshold threshold : thresholds) {
            if (threshold.getEquipmentId().equals(equipmentId)) {
                result.add(threshold);
            }
        }
        return result;
    }

    // Finds or returns .
    public Threshold find(String equipmentId, Metric metric) {
        for (Threshold threshold : thresholds) {
            if (threshold.getEquipmentId().equals(equipmentId)
                    && threshold.getMetric() == metric) {
                return threshold;
            }
        }
        return null;
    }

    public ArrayList<Threshold> getActiveThresholdsByEquipmentId(String equipmentId) {
        ArrayList<Threshold> result = new ArrayList<>();
        for (Threshold threshold : thresholds) {
            if (threshold.getEquipmentId().equals(equipmentId) && threshold.isActive()) {
                result.add(threshold);
            }
        }
        return result;
    }

    // Removes threshold by id.
    public void removeThresholdById(String id) {
        Threshold threshold = getThresholdById(id);
        if (threshold != null) {
            int index = thresholds.indexOf(threshold);
            thresholds.remove(index);
            try {
                saveChanges();
            } catch (RuntimeException exception) {
                thresholds.add(index, threshold);
                throw exception;
            }
        }
    }

    // Saves the changes.
    public void saveChanges() {
        if (storage == null) {
            return;
        }
        ArrayList<ArrayList<String>> records = new ArrayList<>();
        for (Threshold threshold : thresholds) {
            ArrayList<String> fields = new ArrayList<>();
            fields.add(threshold.getId());
            fields.add(threshold.getEquipmentId());
            fields.add(threshold.getMetric().name());
            fields.add(Double.toString(threshold.getMinValue()));
            fields.add(Double.toString(threshold.getMaxValue()));
            fields.add(Boolean.toString(threshold.isActive()));
            records.add(fields);
        }
        storage.writeRecords(FILE_NAME, records);
    }
}
