package storage;

import java.nio.file.Path;

public final class FileInstallationRepository extends repository.InstallationRepository {

//Creates a new FileInstallationRepository object.
    public FileInstallationRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
