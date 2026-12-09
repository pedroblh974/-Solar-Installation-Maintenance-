package repository;

import java.nio.file.Path;
import java.util.ArrayList;
import model.Installation;
import storage.FileStorage;
import exception.DuplicateIdException;
import exception.UnknownInstallationException;

public class InstallationRepository {

    private static final String FILE_NAME = "installations.txt";
    private final ArrayList<Installation> installations = new ArrayList<>();
    private final FileStorage storage;

    public InstallationRepository() {
        storage = null;
    }

    public InstallationRepository(Path dataDirectory) {
        storage = new FileStorage(dataDirectory);
        for (ArrayList<String> fields : storage.readRecords(FILE_NAME)) {
            FileStorage.requireFieldCount(fields, 5, FILE_NAME);
            try {
                Installation installation = new Installation(fields.get(0), fields.get(1),
                        FileStorage.parseDouble(fields.get(2), "capacity", FILE_NAME),
                        fields.get(3));
                installation.setStatus(
                        FileStorage.parseBoolean(fields.get(4), "status", FILE_NAME));
                installations.add(installation);
            } catch (IllegalArgumentException exception) {
                throw new IllegalStateException(
                        "Invalid installation record in " + FILE_NAME, exception);
            }
        }
    }

    public void addInstallation(Installation installation) {
        for (Installation i : installations) {
            if (i.getId().equals(installation.getId())) {
                throw new DuplicateIdException(installation.getId());
            }
        }

        installations.add(installation);
        try {
            saveChanges();
        } catch (RuntimeException exception) {
            installations.remove(installation);
            throw exception;
        }
    }

    public Installation getInstallationById(String id) {
        for (Installation installation : installations) {
            if (installation.getId().equals(id)) {
                return installation;
            }
        }
        throw new UnknownInstallationException(id);
    }

    public ArrayList<Installation> getAllInstallations() {
        return installations;
    }

    public void removeInstallationById(String id) {
        Installation installation = getInstallationById(id);
        int index = installations.indexOf(installation);
        installations.remove(index);

        try {
            saveChanges();
        } catch (RuntimeException exception) {
            installations.add(index, installation);
            throw exception;
        }
    }

    public void saveChanges() {
        if (storage == null) {
            return;
        }

        ArrayList<ArrayList<String>> records = new ArrayList<>();

        for (Installation installation : installations) {
            ArrayList<String> fields = new ArrayList<>();
            fields.add(installation.getId());
            fields.add(installation.getName());
            fields.add(Double.toString(installation.getCapacity()));
            fields.add(installation.getLocation());
            fields.add(Boolean.toString(installation.isStatus()));
            records.add(fields);
        }

        storage.writeRecords(FILE_NAME, records);
    }
}