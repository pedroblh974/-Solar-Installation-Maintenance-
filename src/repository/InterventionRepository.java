package repository;

import exception.DuplicateIdException;
import java.util.ArrayList;
import model.Intervention;

public class InterventionRepository {

    private ArrayList<Intervention> interventions;

    public InterventionRepository() {
        this.interventions = new ArrayList<>();
    }

    public void addIntervention(Intervention intervention) {
        if (intervention == null) {
            throw new IllegalArgumentException("intervention cannot be null");
        }
        if (getInterventionById(intervention.getId()) != null) {
            throw new DuplicateIdException(intervention.getId());
        }
        interventions.add(intervention);
    }

    public Intervention getInterventionById(String id) {
        for (Intervention intervention : interventions) {
            if (intervention.getId().equals(id)) {
                return intervention;
            }
        }
        return null;
    }

    public ArrayList<Intervention> getAllInterventions() {
        return interventions;
    }

    public void removeInterventionById(String id) {
        Intervention intervention = getInterventionById(id);
        if (intervention != null) {
            interventions.remove(intervention);
        }
    }
}
