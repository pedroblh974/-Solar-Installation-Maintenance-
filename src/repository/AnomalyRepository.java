package repository;

import java.util.ArrayList;
import model.Anomaly;

public class AnomalyRepository {

    ArrayList<Anomaly> anomalyList = new ArrayList<>();

    public void addAnomaly(Anomaly anomaly) {
        anomalyList.add(anomaly);
    }

    public Anomaly getAnomalyById(String id) {
        for (Anomaly anomaly : anomalyList) {
            if (anomaly.getId().equals(id)) {
                return anomaly;
            }
        }
        return null;
    }


    public Anomaly findActive(Equipment equipment, Unit unit) {
        for (Anomaly a : anomalyList) {
            if (a != null && a.getStatus() == "active" && (a.getEquipment()).equals(equipment)
                    && a.getReading().getUnit() == unit) {
                return a;
            }
        }
        return null;    
    }

    public Anomaly[] getActive() {
        Anomaly[] result = new Anomaly[100];
        for (Anomaly a : anomalys) {
            if (a != null && a.getStatus()) {
                result[count] = a;
                count++;
            }
        }
        return result;
    }

    public ArrayList<Anomaly> getAllAnomalys() {
        return new ArrayList<>(anomalyList);
    }

}
