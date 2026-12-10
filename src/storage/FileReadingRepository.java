package storage;

import java.nio.file.Path;

public final class FileReadingRepository extends repository.ReadingRepository {

//Creates a new FileReadingRepository object.
    public FileReadingRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
