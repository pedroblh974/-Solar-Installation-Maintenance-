package storage;

import java.nio.file.Path;
import java.util.List;

import model.ReturnCheck;
import repository.ReturnCheckRepository;

public final class FileReturnCheckRepository extends TextFileRepository<ReturnCheck>
        implements ReturnCheckRepository {
    public FileReturnCheckRepository(Path directory) {
        super(directory, DataFiles.RETURN_CHECKS);
    }

    @Override
    protected int expectedFieldCount() {
        return 7;
    }

    @Override
    protected List<String> toFields(ReturnCheck check) {
        return List.of(check.getId(), check.getInterventionId(), check.getCheckDate(),
                check.getChecker(), check.getResult(), value(check.getVerificationReadingId()),
                value(check.getComment()));
    }

    @Override
    protected ReturnCheck fromFields(List<String> fields, String location) {
        return new ReturnCheck(fields.get(0), fields.get(1), fields.get(2), fields.get(3),
                fields.get(4), optional(fields.get(5)), optional(fields.get(6)));
    }
}
