package repository;

import java.util.ArrayList;
import model.Metric;
import model.Threshold;

public class ThresholdRepository {
    private ArrayList<Threshold> thresholds;

    public ThresholdRepository() {
        this.thresholds = new ArrayList<>();
    }

    public void addThreshold(Threshold threshold) {
        thresholds.add(threshold);
    }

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

    public void removeThresholdById(String id) {
        Threshold threshold = getThresholdById(id);
        if (threshold != null) {
            thresholds.remove(threshold);
        }
    }
}