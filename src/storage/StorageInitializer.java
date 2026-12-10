package storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class StorageInitializer {

//Creates a new StorageInitializer object.
    private StorageInitializer() {
    }

//Prepares the storage files.
    public static void initialize(Path directory) {
        try {
            Files.createDirectories(directory);
            for (String fileName : DataFiles.all()) {
                Path file = directory.resolve(fileName);
                if (!Files.exists(file)) {
                    Files.writeString(file, "", StandardCharsets.UTF_8);
                }
            }
        } catch (IOException exception) {
//Handles illegal state exception.
            throw new IllegalStateException(
                    "Cannot initialize data directory " + directory.toAbsolutePath(), exception);
        }
    }
}
