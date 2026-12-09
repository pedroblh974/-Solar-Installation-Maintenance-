package service;

import exception.DuplicateIdException;
import exception.UnknownInterventionException;
import java.util.ArrayList;
import model.Intervention;
import repository.InterventionRepository;

public class MaintenanceService {

    private final InterventionRepository interventionRepository;

    public MaintenanceService(InterventionRepository interventionRepository) {
        this.interventionRepository = interventionRepository;
    }

    public void addIntervention(Intervention intervention) {
        if (intervention == null) {
            throw new IllegalArgumentException("Intervention cannot be null");
        }
        if (interventionRepository.getInterventionById(intervention.getId()) != null) {
            throw new DuplicateIdException(intervention.getId());
        }
        interventionRepository.addIntervention(intervention);
    }

    public Intervention getInterventionById(String id) {
        Intervention intervention = interventionRepository.getInterventionById(id);
        if (intervention == null) {
            throw new UnknownInterventionException(id);
        }
        return intervention;
    }

    public ArrayList<Intervention> getAllInterventions() {
        return interventionRepository.getAllInterventions();
    }

    public void removeInterventionById(String id) {
        getInterventionById(id);
        interventionRepository.removeInterventionById(id);
    }

    public void saveChanges() {
        interventionRepository.saveChanges();
    }
}
