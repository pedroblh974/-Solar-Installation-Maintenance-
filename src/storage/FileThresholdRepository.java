package storage;

import java.nio.file.Path;

public final class FileThresholdRepository extends repository.ThresholdRepository {

    public FileThresholdRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
