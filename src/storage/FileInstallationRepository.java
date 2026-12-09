package storage;

import java.nio.file.Path;
import java.util.List;

import model.Installation;
import repository.InstallationRepository;

public final class FileInstallationRepository extends TextFileRepository<Installation>
        implements InstallationRepository {
    public FileInstallationRepository(Path directory) {
        super(directory, DataFiles.INSTALLATIONS);
    }

    @Override
    protected int expectedFieldCount() {
        return 5;
    }

    @Override
    protected List<String> toFields(Installation installation) {
        return List.of(installation.getId(), installation.getName(),
                Double.toString(installation.getCapacityKw()), installation.getLocation(),
                Boolean.toString(installation.isActive()));
    }

    @Override
    protected Installation fromFields(List<String> fields, String location) {
        double capacity = parseDoubleField(fields.get(2), "installation capacity", location);
        boolean active = parseBooleanField(fields.get(4), "installation active", location);
        return new Installation(fields.get(0), fields.get(1), capacity, fields.get(3), active);
    }
}
