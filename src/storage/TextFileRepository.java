package storage;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Identifiable;

public abstract class TextFileRepository<T extends Identifiable> {

    private final Path file;
    private final ArrayList<T> records = new ArrayList<>();

    // Creates a new TextFileRepository object.
    protected TextFileRepository(Path directory, String fileName) {
        this.file = directory.resolve(fileName);
        load();
    }

    // Converts an object into fields for storage.
    protected abstract List<String> toFields(T entity);

    // Creates an object from stored fields.
    protected abstract T fromFields(List<String> fields, String location);

    // Returns the number of fields expected in a record.
    protected abstract int expectedFieldCount();

    // Returns all stored items.
    public ArrayList<T> findAll() {
        return new ArrayList<>(records);
    }

    // Finds an item by its ID.
    public Optional<T> findById(String id) {
        for (T record : records) {
            if (record.getId().equals(id)) {
                return Optional.of(record);
            }
        }
        return Optional.empty();
    }

    // Adds .
    public void add(T entity) {
        if (entity == null) {
            // Handles illegal argument exception.
            throw new IllegalArgumentException("Entity cannot be null");
        }
        if (findById(entity.getId()).isPresent()) {
            // Handles illegal argument exception.
            throw new IllegalArgumentException("Duplicate id: " + entity.getId());
        }
        records.add(entity);
        try {
            flush();
        } catch (RuntimeException exception) {
            records.remove(entity);
            throw exception;
        }
    }

    // Removes an item using its ID.
    public void removeById(String id) {
        T entity = findById(id).orElse(null);
        if (entity == null) {
            return;
        }
        int index = records.indexOf(entity);
        records.remove(index);
        try {
            flush();
        } catch (RuntimeException exception) {
            records.add(index, entity);
            throw exception;
        }
    }

    // Writes the current data to storage.
    public void flush() {
        ArrayList<List<String>> fields = new ArrayList<>();
        for (T record : records) {
            fields.add(toFields(record));
        }
        FileStorage.writeRecords(file, fields);
    }

    // Loads the saved data.
    private void load() {
        List<List<String>> fields = FileStorage.readRecords(file);
        for (int index = 0; index < fields.size(); index++) {
            List<String> record = fields.get(index);
            String location = file.getFileName() + " line " + (index + 1);
            if (record.size() != expectedFieldCount()) {
                // Handles illegal state exception.
                throw new IllegalStateException("Invalid field count at " + location
                        + ": expected " + expectedFieldCount() + ", found " + record.size());
            }
            records.add(fromFields(record, location));
        }
    }
}
