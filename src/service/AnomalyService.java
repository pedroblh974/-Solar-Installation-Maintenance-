package service;

import java.util.ArrayList;
import model.Anomaly;
import model.Equipment;
import model.Reading;
import model.Threshold;
import repository.AnomalyRepository;
import repository.ThresholdRepository;

public class AnomalyService {

    private final AnomalyRepository anomalyRepository;
    private final ThresholdRepository thresholdRepository;

    public AnomalyService(AnomalyRepository anomalyRepository) {
        this(anomalyRepository, new ThresholdRepository());
    }

    public AnomalyService(AnomalyRepository anomalyRepository, ThresholdRepository thresholdRepository) {
        this.anomalyRepository = anomalyRepository;
        this.thresholdRepository = thresholdRepository;
    }

    public String checkReading(Reading reading) {
        Equipment equipment = reading.getEquipment();
        if (equipment == null) {
            return "";
        }
        Threshold threshold = thresholdRepository.find(equipment.getId(), reading.getMetric());

        if (threshold == null || !threshold.isExceeded(reading.getValue())) {
            return "";   // no rule for this metric, or the value is fine
        }
        
        if (anomalyRepository.findActive(equipment, reading.getUnit()) != null) {
            return "Threshold breached, but an anomaly is already active: no duplicate.";
        }
        String description = reading.getMetric() + " = " + reading.getValue() + " "
                + reading.getUnit() + " (" + threshold.toString() + ")";
        Anomaly anomaly = new Anomaly(anomalyRepository.nextId(), equipment, reading,
                threshold, description, threshold.getSeverity(), reading.getDateTime(),
                null, Anomaly.status_active);
        anomalyRepository.addAnomaly(anomaly);
        equipment.setStatus(false);
        return "THRESHOLD BREACHED -> " + anomaly;
    }



    public void addAnomaly(Anomaly anomaly) {
        anomalyRepository.addAnomaly(anomaly);
    }

    public Anomaly getAnomalyById(String id) {
        return anomalyRepository.getAnomalyById(id);
    }

    public ArrayList<Anomaly> getAllAnomalys() {
        return anomalyRepository.getAllAnomalys();
    }
}