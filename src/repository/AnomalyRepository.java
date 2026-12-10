package repository;

import exception.DuplicateIdException;
import java.nio.file.Path;
import java.util.ArrayList;
import model.Anomaly;
import model.DomainValidation;
import storage.FileStorage;

public class AnomalyRepository {

    private static final String FILE_NAME = "anomalies.txt";
    private final ArrayList<Anomaly> anomalys = new ArrayList<>();
    private final FileStorage storage;

    // Creates a new AnomalyRepository object.
    public AnomalyRepository() {
        storage = null;
    }

    // Creates a new AnomalyRepository object.
    public AnomalyRepository(Path dataDirectory) {
        storage = new FileStorage(dataDirectory);
        for (ArrayList<String> fields : storage.readRecords(FILE_NAME)) {
            FileStorage.requireFieldCount(fields, 8, FILE_NAME);
            try {
                Anomaly anomaly = new Anomaly(fields.get(0), fields.get(1), fields.get(2),
                        fields.get(3), fields.get(4), fields.get(5));
                if (Anomaly.status_closed.equals(fields.get(7))) {
                    anomaly.setClosureDate(
                            DomainValidation.requireDate(fields.get(6), "closure date"));
                    anomaly.setStatus(Anomaly.status_closed);
                } else if (Anomaly.status_active.equals(fields.get(7))) {
                    if (!fields.get(6).isEmpty()) {
                        // Handles illegal argument exception.
                        throw new IllegalArgumentException(
                                "Active anomaly has a closure date");
                    }
                } else {
                    // Handles illegal argument exception.
                    throw new IllegalArgumentException(
                            "Invalid anomaly status: " + fields.get(7));
                }
                anomalys.add(anomaly);
            } catch (IllegalArgumentException exception) {
                // Handles illegal state exception.
                throw new IllegalStateException("Invalid anomaly record in " + FILE_NAME,
                        exception);
            }
        }
    }

    // Adds a new anomaly.
    public void addAnomaly(Anomaly anomaly) {
        if (getAnomalyById(anomaly.getId()) != null) {
            // Handles duplicate id exception.
            throw new DuplicateIdException(anomaly.getId());
        }
        anomalys.add(anomaly);
        try {
            saveChanges();
        } catch (RuntimeException exception) {
            anomalys.remove(anomaly);
            throw exception;
        }
    }

    // Gets the values stored in this object.
    public Anomaly getAnomalyById(String id) {
        for (Anomaly anomaly : anomalys) {
            if (anomaly.getId().equals(id)) {
                return anomaly;
            }
        }
        return null;
    }

    // Returns the active anomalies.
    public Anomaly findActive(String equipmentId) {
        for (Anomaly anomaly : anomalys) {
            if (anomaly.isActive() && anomaly.getEquipmentId().equals(equipmentId)) {
                return anomaly;
            }
        }
        return null;
    }

    // Returns the active anomalies.
    public Anomaly findActive(String equipmentId, String thresholdId) {
        for (Anomaly anomaly : anomalys) {
            if (anomaly.isActive() && anomaly.isSameProblem(equipmentId, thresholdId)) {
                return anomaly;
            }
        }
        return null;
    }

    // Creates the next available ID.
    public String nextId() {
        int candidate = 1;
        while (getAnomalyById("AN-" + candidate) != null) {
            candidate++;
        }
        return "AN-" + candidate;
    }

    public ArrayList<Anomaly> getActive() {
        ArrayList<Anomaly> active = new ArrayList<>();
        for (Anomaly anomaly : anomalys) {
            if (anomaly.isActive()) {
                active.add(anomaly);
            }
        }
        return active;
    }

    public ArrayList<Anomaly> getAllAnomalys() {
        return new ArrayList<>(anomalys);
    }

    // Saves the changes.
    public void saveChanges() {
        if (storage == null) {
            return;
        }
        ArrayList<ArrayList<String>> records = new ArrayList<>();
        for (Anomaly anomaly : anomalys) {
            ArrayList<String> fields = new ArrayList<>();
            fields.add(anomaly.getId());
            fields.add(anomaly.getEquipmentId());
            fields.add(anomaly.getReadingId());
            fields.add(anomaly.getThresholdId());
            fields.add(anomaly.getDescription());
            fields.add(anomaly.getDetectionDate());
            fields.add(anomaly.getClosureDate() == null ? "" : anomaly.getClosureDate());
            fields.add(anomaly.getStatus());
            records.add(fields);
        }
        storage.writeRecords(FILE_NAME, records);
    }
}
