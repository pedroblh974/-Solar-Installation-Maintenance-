package storage;

import java.nio.file.Path;
import java.util.List;

import model.Intervention;
import repository.InterventionRepository;

public final class FileInterventionRepository extends TextFileRepository<Intervention>
        implements InterventionRepository {
    public FileInterventionRepository(Path directory) {
        super(directory, DataFiles.INTERVENTIONS);
    }

    @Override
    protected int expectedFieldCount() {
        return 12;
    }

    @Override
    protected List<String> toFields(Intervention intervention) {
        return List.of(intervention.getId(), intervention.getAnomalyId(), intervention.getTechnician(),
                intervention.getStartDate(), intervention.getType(), value(intervention.getWorkReport()),
                value(intervention.getPartReplaced()), Double.toString(intervention.getCost()),
                Double.toString(intervention.getDurationHours()), intervention.getStatus(),
                value(intervention.getClosureDate()), value(intervention.getReturnCheckId()));
    }

    @Override
    protected Intervention fromFields(List<String> fields, String location) {
        return new Intervention(fields.get(0), fields.get(1), fields.get(2), fields.get(3),
                fields.get(4), optional(fields.get(5)), optional(fields.get(6)),
                parseDoubleField(fields.get(7), "intervention cost", location),
                parseDoubleField(fields.get(8), "intervention duration", location),
                fields.get(9), optional(fields.get(10)), optional(fields.get(11)));
    }
}
