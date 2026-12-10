package storage;

import java.nio.file.Path;

public final class FileInterventionRepository extends repository.InterventionRepository {

//Creates a new FileInterventionRepository object.
    public FileInterventionRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
