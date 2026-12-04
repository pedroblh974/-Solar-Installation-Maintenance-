package repository;

import java.util.ArrayList;
import model.Anomaly;
import model.Equipment;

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


    public Anomaly findActive(Equipment equipment, String unit) {
        for (Anomaly a : anomalyList) {
            if (a != null && a.isActive() && a.getEquipmentId().equals(equipment.getId())
                    && a.getReading().getUnit().equals(unit)) {
                return a;
            }
        }
        return null;    
    }

    public String nextId() {
        return "AN-" + (anomalyList.size() + 1);
    }

    public Anomaly[] getActive() {
        ArrayList<Anomaly> active = new ArrayList<>();
        for (Anomaly a : anomalyList) {
            if (a != null && a.isActive()) {
                active.add(a);
            }
        }
        return active.toArray(new Anomaly[0]);
    }

    public ArrayList<Anomaly> getAllAnomalys() {
        return new ArrayList<>(anomalyList);
    }

}
