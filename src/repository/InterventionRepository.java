package repository;

import exception.DuplicateIdException;
import java.nio.file.Path;
import java.util.ArrayList;
import model.Intervention;
import storage.FileStorage;

public class InterventionRepository {

    private static final String FILE_NAME = "interventions.txt";
    private final ArrayList<Intervention> interventions = new ArrayList<>();
    private final FileStorage storage;

//Creates a new InterventionRepository object.
    public InterventionRepository() {
        storage = null;
    }

//Creates a new InterventionRepository object.
    public InterventionRepository(Path dataDirectory) {
        storage = new FileStorage(dataDirectory);
        for (ArrayList<String> fields : storage.readRecords(FILE_NAME)) {
            FileStorage.requireFieldCount(fields, 9, FILE_NAME);
            try {
                Intervention intervention = new Intervention(fields.get(0), fields.get(1),
                        fields.get(2), fields.get(3));
                if (!fields.get(5).isEmpty()) {
                    intervention.setReport(fields.get(5), fields.get(6), fields.get(7),
                            fields.get(8), fields.get(4));
                } else if (!"00/00/0000".equals(fields.get(4))) {
//Handles illegal argument exception.
                    throw new IllegalArgumentException(
                            "End date exists without an intervention report");
                }
                interventions.add(intervention);
            } catch (IllegalArgumentException exception) {
//Handles illegal state exception.
                throw new IllegalStateException(
                        "Invalid intervention record in " + FILE_NAME, exception);
            }
        }
    }

//Adds a new intervention.
    public void addIntervention(Intervention intervention) {
        if (intervention == null) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("intervention cannot be null");
        }
        if (getInterventionById(intervention.getId()) != null) {
//Handles duplicate id exception.
            throw new DuplicateIdException(intervention.getId());
        }
        interventions.add(intervention);
        try {
            saveChanges();
        } catch (RuntimeException exception) {
            interventions.remove(intervention);
            throw exception;
        }
    }

//Gets the values stored in this object.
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

//Removes an intervention using its ID.
    public void removeInterventionById(String id) {
        Intervention intervention = getInterventionById(id);
        if (intervention != null) {
            int index = interventions.indexOf(intervention);
            interventions.remove(index);
            try {
                saveChanges();
            } catch (RuntimeException exception) {
                interventions.add(index, intervention);
                throw exception;
            }
        }
    }

//Saves the changes.
    public void saveChanges() {
        if (storage == null) {
            return;
        }
        ArrayList<ArrayList<String>> records = new ArrayList<>();
        for (Intervention intervention : interventions) {
            ArrayList<String> fields = new ArrayList<>();
            fields.add(intervention.getId());
            fields.add(intervention.getAnomalyId());
            fields.add(intervention.getTechnician());
            fields.add(intervention.getStartDate());
            fields.add(intervention.getEndDate());
            fields.add(intervention.getType() == null ? "" : intervention.getType());
            fields.add(intervention.getDescription());
            fields.add(intervention.getPartsReplaced());
            fields.add(intervention.getCost());
            records.add(fields);
        }
        storage.writeRecords(FILE_NAME, records);
    }
}
