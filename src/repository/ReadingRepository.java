package repository;

import java.util.ArrayList;
import model.Metric;
import model.Reading;

public class ReadingRepository {
    private ArrayList<Reading> readings;

    public ReadingRepository() {
        this.readings = new ArrayList<>();
    }

    public void addReading(Reading reading) {
        readings.add(reading);
    }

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

    public void removeReadingById(String id) {
        Reading reading = getReadingById(id);
        if (reading != null) {
            readings.remove(reading);
        }
    }
}
