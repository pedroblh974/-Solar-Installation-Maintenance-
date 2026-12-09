package storage;

import java.nio.file.Path;
import java.util.List;

import model.Threshold;
import repository.ThresholdRepository;

public final class FileThresholdRepository extends TextFileRepository<Threshold>
        implements ThresholdRepository {
    public FileThresholdRepository(Path directory) {
        super(directory, DataFiles.THRESHOLDS);
    }

    @Override
    protected int expectedFieldCount() {
        return 8;
    }

    @Override
    protected List<String> toFields(Threshold threshold) {
        return List.of(threshold.getId(), threshold.getEquipmentId(), threshold.getMetric().name(),
                Double.toString(threshold.getMinValue()), Double.toString(threshold.getMaxValue()),
                threshold.getUnit().name(), threshold.getSeverity(),
                Boolean.toString(threshold.isActive()));
    }

    @Override
    protected Threshold fromFields(List<String> fields, String location) {
        boolean active = parseBooleanField(fields.get(7), "threshold active", location);
        return new Threshold(fields.get(0), fields.get(1), fields.get(2), fields.get(3),
                fields.get(4), fields.get(5), fields.get(6), active);
    }
}
