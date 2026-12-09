package storage;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import exception.StorageException;
import model.Identifiable;
import repository.FlushableRepository;
import repository.InMemoryRepository;

public abstract class TextFileRepository<T extends Identifiable> extends InMemoryRepository<T>
        implements FlushableRepository<T> {
    private final Path file;

    protected TextFileRepository(Path directory, String fileName) {
        this.file = directory.resolve(fileName);
        load();
    }

    protected abstract List<String> toFields(T entity);

    protected abstract T fromFields(List<String> fields, String location);

    protected abstract int expectedFieldCount();

    protected final Path getFile() {
        return file;
    }

    protected final String location(int lineNumber) {
        return file.getFileName() + " line " + lineNumber;
    }

    private void load() {
        List<T> loaded = new ArrayList<>();
        List<List<String>> records = FileStorage.readRecords(file);
        for (int index = 0; index < records.size(); index++) {
            String location = location(index + 1);
            List<String> fields = records.get(index);
            if (fields.size() != expectedFieldCount()) {
                throw new StorageException("Malformed record in " + location + ": expected "
                        + expectedFieldCount() + " fields, found " + fields.size());
            }
            try {
                loaded.add(fromFields(fields, location));
            } catch (StorageException exception) {
                throw exception;
            } catch (RuntimeException exception) {
                throw new StorageException("Invalid record in " + location + ": " + exception.getMessage(),
                        exception);
            }
        }
        try {
            replaceAll(loaded);
        } catch (RuntimeException exception) {
            throw new StorageException("Invalid data in " + file.getFileName() + ": " + exception.getMessage(),
                    exception);
        }
    }

    @Override
    public void flush() {
        FileStorage.writeRecords(file, findAll().stream().map(this::toFields).toList());
    }

    protected static String value(String text) {
        return text == null ? "-" : text;
    }

    protected static String optional(String text) {
        return text == null || text.isBlank() || "-".equals(text) ? null : text;
    }

    protected static boolean parseBooleanField(String text, String fieldName, String location) {
        if (text == null) {
            throw new StorageException("Missing " + fieldName + " in " + location);
        }
        if ("true".equalsIgnoreCase(text)) {
            return true;
        }
        if ("false".equalsIgnoreCase(text)) {
            return false;
        }
        throw new StorageException("Invalid " + fieldName + " in " + location + ": " + text);
    }

    protected static int parseIntField(String text, String fieldName, String location) {
        if (text == null) {
            throw new StorageException("Missing " + fieldName + " in " + location);
        }
        double parsed;
        try {
            parsed = Double.parseDouble(text);
        } catch (NumberFormatException exception) {
            throw new StorageException("Invalid " + fieldName + " in " + location + ": " + text, exception);
        }
        if (!Double.isFinite(parsed) || parsed != Math.rint(parsed)) {
            throw new StorageException("Invalid " + fieldName + " in " + location + ": " + text);
        }
        return (int) parsed;
    }

    protected static double parseDoubleField(String text, String fieldName, String location) {
        if (text == null) {
            throw new StorageException("Missing " + fieldName + " in " + location);
        }
        try {
            return model.DomainValidation.requireNumber(text, fieldName);
        } catch (IllegalArgumentException exception) {
            throw new StorageException("Invalid " + fieldName + " in " + location + ": " + text, exception);
        }
    }
}
