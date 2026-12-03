package service;

import java.util.ArrayList;
import model.Anomaly;
import repository.AnomalyRepository;

public class AnomalyService {

    private final AnomalyRepository anomalyRepository;

    public AnomalyService(AnomalyRepository anomalyRepository) {
        this.anomalyRepository = anomalyRepository;
    }


    

    public String checkReading(Reading reading) {
        Equipment equipment = reading.getEquipment();
        Threshold threshold = thresholdRepository.find(equipment.getType(), reading.getMetric());

        if (threshold == null || !threshold.problem(reading.getValue())) {
            return "";   // no rule for this metric, or the value is fine
        }
        
        if (anomalyRepository.findActive(equipment, reading.getUnit()()) != null) {
            return "Threshold breached, but an anomaly is already active: no duplicate.";
        }
        String description = reading.getUnit()() + " = " + reading.getValue() + " "
                + reading.getUnit() + " (" + threshold.describe() + ")";
        Anomaly anomaly = new Anomaly(anomalyRepository.nextId(), equipment, reading,
                threshold, description, reading.getDate());
        anomalyRepository.add(anomaly);
        equipment.setStatus(Equipment.FAULTY);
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