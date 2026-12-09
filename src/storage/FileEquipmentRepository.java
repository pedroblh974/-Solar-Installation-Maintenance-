package storage;

import java.nio.file.Path;

public final class FileEquipmentRepository extends repository.EquipmentRepository {

    public FileEquipmentRepository(Path dataDirectory) {
        super(dataDirectory);
    }
}
