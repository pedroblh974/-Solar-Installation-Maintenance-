package storage;

import java.nio.file.Path;

public final class FileInterventionRepository extends repository.InterventionRepository {

    public FileInterventionRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
