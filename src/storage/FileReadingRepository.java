package storage;

import java.nio.file.Path;
import java.util.List;

import model.Metric;
import model.Reading;
import model.Unit;
import repository.ReadingRepository;

public final class FileReadingRepository extends TextFileRepository<Reading>
        implements ReadingRepository {
    public FileReadingRepository(Path directory) {
        super(directory, DataFiles.READINGS);
    }

    @Override
    protected int expectedFieldCount() {
        return 6;
    }

    @Override
    protected List<String> toFields(Reading reading) {
        return List.of(reading.getId(), reading.getEquipmentId(), reading.getDate(),
                reading.getMetric().name(), Double.toString(reading.getValue()),
                reading.getUnit().name());
    }

    @Override
    protected Reading fromFields(List<String> fields, String location) {
        return new Reading(fields.get(0), fields.get(1), fields.get(2),
                Metric.parse(fields.get(3)), parseDoubleField(fields.get(4), "reading value", location),
                Unit.parse(fields.get(5)));
    }
}
