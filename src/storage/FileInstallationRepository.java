package storage;

import java.nio.file.Path;

public final class FileInstallationRepository extends repository.InstallationRepository {

    public FileInstallationRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
