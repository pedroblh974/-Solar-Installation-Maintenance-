package storage;

import java.nio.file.Path;

public final class FileEquipmentRepository extends repository.EquipmentRepository {

//Creates a new FileEquipmentRepository object.
    public FileEquipmentRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
