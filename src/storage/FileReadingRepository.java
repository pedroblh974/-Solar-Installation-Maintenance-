package storage;

import java.nio.file.Path;

public final class FileReadingRepository extends repository.ReadingRepository {

    public FileReadingRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
