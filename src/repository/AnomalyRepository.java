
import java.util.ArrayList;
import model.Anomaly;

class AnomalyRepository {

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

    public ArrayList<Anomaly> getAllAnomalys() {
        return new ArrayList<>(anomalyList);
    }

}
