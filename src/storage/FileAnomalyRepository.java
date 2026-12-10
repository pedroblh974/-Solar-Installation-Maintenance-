package storage;

import java.nio.file.Path;

public final class FileAnomalyRepository extends repository.AnomalyRepository {

//Creates a new FileAnomalyRepository object.
    public FileAnomalyRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
