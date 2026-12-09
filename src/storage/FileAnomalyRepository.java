package storage;

import java.nio.file.Path;

public final class FileAnomalyRepository extends repository.AnomalyRepository {

    public FileAnomalyRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
