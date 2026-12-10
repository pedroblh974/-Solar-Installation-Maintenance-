package storage;

import java.nio.file.Path;

public final class FileThresholdRepository extends repository.ThresholdRepository {

//Creates a new FileThresholdRepository object.
    public FileThresholdRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
