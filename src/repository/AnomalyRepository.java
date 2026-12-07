package repository;

import exception.DuplicateIdException;
import exception.InvalidAnomalyException;
import java.util.ArrayList;
import model.Anomaly;

public class AnomalyRepository {

    private ArrayList<Anomaly> anomalys;

    public AnomalyRepository() {
        this.anomalys = new ArrayList<>();
    }

    public void addAnomaly(Anomaly anomaly) {
        if (anomaly == null) {
            throw new InvalidAnomalyException("Anomaly cannot be null");
        }
        if (getAnomalyById(anomaly.getId()) != null) {
            throw new DuplicateIdException(anomaly.getId());
        }
        anomalys.add(anomaly);
    }

    public Anomaly getAnomalyById(String id) {
        for (Anomaly anomaly : anomalys) {
            if (anomaly.getId().equals(id)) {
                return anomaly;
            }
        }
        return null;
    }

    public Anomaly findActive(String equipmentId) {
        for (Anomaly a : anomalys) {
            if (a.isActive() && (a.getEquipmentId()).equals(equipmentId)) {
                return a;
            }
        }
        return null;
    }

    public String nextId() {
        return "AN-" + (anomalys.size() + 1);
    }

    public ArrayList<Anomaly> getActive() {
        ArrayList<Anomaly> active = new ArrayList<>();
        for (Anomaly a : anomalys) {
            if (a.isActive()) {
                active.add(a);
            }
        }
        return active;
    }

    public ArrayList<Anomaly> getAllAnomalys() {
        return new ArrayList<>(anomalys);
    }

}
