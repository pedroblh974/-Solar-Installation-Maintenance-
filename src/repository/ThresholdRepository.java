package repository;

import java.util.ArrayList;
import model.Threshold;

public class ThresholdRepository {

    private final ArrayList<Threshold> thresholds = new ArrayList<>();

    public void addThreshold(Threshold threshold) {
        thresholds.add(threshold);
    }

    public Threshold find(String equipmentId, String metric) {
        for (Threshold threshold : thresholds) {
            if (equipmentId != null && equipmentId.equals(threshold.getEquipmentId())
                    && metric != null && metric.equals(threshold.getMetric())) {
                return threshold;
            }
        }
        return null;
    }

    public ArrayList<Threshold> getAllThresholds() {
        return new ArrayList<>(thresholds);
    }
}