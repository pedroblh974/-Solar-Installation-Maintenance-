package service;

import exception.DuplicateIdException;
import exception.UnknownInterventionException;
import java.util.ArrayList;
import model.Intervention;
import repository.InterventionRepository;

public class MaintenanceService {

    private final InterventionRepository interventionRepository;

//Creates a new MaintenanceService object.
    public MaintenanceService(InterventionRepository interventionRepository) {
        this.interventionRepository = interventionRepository;
    }

//Adds a new intervention.
    public void addIntervention(Intervention intervention) {
        if (intervention == null) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Intervention cannot be null");
        }
        if (interventionRepository.getInterventionById(intervention.getId()) != null) {
//Handles duplicate id exception.
            throw new DuplicateIdException(intervention.getId());
        }
        interventionRepository.addIntervention(intervention);
    }

//Gets the values stored in this object.
    public Intervention getInterventionById(String id) {
        Intervention intervention = interventionRepository.getInterventionById(id);
        if (intervention == null) {
//Handles unknown intervention exception.
            throw new UnknownInterventionException(id);
        }
        return intervention;
    }

    public ArrayList<Intervention> getAllInterventions() {
        return interventionRepository.getAllInterventions();
    }

//Removes an intervention using its ID.
    public void removeInterventionById(String id) {
        getInterventionById(id);
        interventionRepository.removeInterventionById(id);
    }

//Saves the changes.
    public void saveChanges() {
        interventionRepository.saveChanges();
    }
}
