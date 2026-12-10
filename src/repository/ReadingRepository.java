package repository;

import java.nio.file.Path;
import java.util.ArrayList;
import model.Metric;
import model.Reading;
import storage.FileStorage;

public class ReadingRepository {

    private static final String FILE_NAME = "readings.txt";
    private final ArrayList<Reading> readings = new ArrayList<>();
    private final FileStorage storage;

//Creates a new ReadingRepository object.
    public ReadingRepository() {
        storage = null;
    }

//Creates a new ReadingRepository object.
    public ReadingRepository(Path dataDirectory) {
        storage = new FileStorage(dataDirectory);
        for (ArrayList<String> fields : storage.readRecords(FILE_NAME)) {
            if (fields.size() != 6 && fields.size() != 7) {
//Handles illegal state exception.
                throw new IllegalStateException("Invalid field count at " + FILE_NAME
                        + ": expected 6 or 7, found " + fields.size());
            }
            try {
                readings.add(new Reading(fields.get(0), fields.get(1),
                        Metric.valueOf(fields.get(2)),
                        FileStorage.parseDouble(fields.get(3), "reading value", FILE_NAME),
                        fields.get(4), fields.size() == 7 ? fields.get(5) : "",
                        fields.get(fields.size() - 1)));
            } catch (IllegalArgumentException exception) {
//Handles illegal state exception.
                throw new IllegalStateException("Invalid reading record in " + FILE_NAME,
                        exception);
            }
        }
    }

//Adds a new reading.
    public void addReading(Reading reading) {
        readings.add(reading);
        try {
            saveChanges();
        } catch (RuntimeException exception) {
            readings.remove(reading);
            throw exception;
        }
    }

//Gets the values stored in this object.
    public Reading getReadingById(String id) {
        for (Reading reading : readings) {
            if (reading.getId().equals(id)) {
                return reading;
            }
        }
        return null;
    }

    public ArrayList<Reading> getAllReadings() {
        return readings;
    }

    public ArrayList<Reading> getReadingsByEquipmentId(String equipmentId) {
        ArrayList<Reading> result = new ArrayList<>();
        for (Reading reading : readings) {
            if (reading.getEquipmentId().equals(equipmentId)) {
                result.add(reading);
            }
        }
        return result;
    }

    public ArrayList<Reading> getReadingsByEquipmentIdAndMetric(String equipmentId, Metric metric) {
        ArrayList<Reading> result = new ArrayList<>();
        for (Reading reading : readings) {
            if (reading.getEquipmentId().equals(equipmentId)
                    && reading.getMetric() == metric) {
                result.add(reading);
            }
        }
        return result;
    }

//Removes  reading by id.
    public void removeReadingById(String id) {
        Reading reading = getReadingById(id);
        if (reading != null) {
            int index = readings.indexOf(reading);
            readings.remove(index);
            try {
                saveChanges();
            } catch (RuntimeException exception) {
                readings.add(index, reading);
                throw exception;
            }
        }
    }

//Saves the changes.
    public void saveChanges() {
        if (storage == null) {
            return;
        }
        ArrayList<ArrayList<String>> records = new ArrayList<>();
        for (Reading reading : readings) {
            ArrayList<String> fields = new ArrayList<>();
            fields.add(reading.getId());
            fields.add(reading.getEquipmentId());
            fields.add(reading.getMetric().name());
            fields.add(Double.toString(reading.getValue()));
            fields.add(reading.getDateTime());
            fields.add(reading.getSource());
            fields.add(reading.getOperator());
            records.add(fields);
        }
        storage.writeRecords(FILE_NAME, records);
    }
}
