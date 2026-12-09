package storage;

import java.nio.file.Path;
import java.util.List;

import model.Anomaly;
import repository.AnomalyRepository;

public final class FileAnomalyRepository extends TextFileRepository<Anomaly>
        implements AnomalyRepository {
    public FileAnomalyRepository(Path directory) {
        super(directory, DataFiles.ANOMALIES);
    }

    @Override
    protected int expectedFieldCount() {
        return 9;
    }

    @Override
    protected List<String> toFields(Anomaly anomaly) {
        return List.of(anomaly.getId(), anomaly.getEquipmentId(), anomaly.getReadingId(),
                anomaly.getThresholdId(), anomaly.getDescription(), anomaly.getSeverity(),
                anomaly.getDetectionDate(), value(anomaly.getClosureDate()), anomaly.getStatus());
    }

    @Override
    protected Anomaly fromFields(List<String> fields, String location) {
        return new Anomaly(fields.get(0), fields.get(1), fields.get(2), fields.get(3),
                fields.get(4), fields.get(5), fields.get(6), optional(fields.get(7)), fields.get(8));
    }
}
