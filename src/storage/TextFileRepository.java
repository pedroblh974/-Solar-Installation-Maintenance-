package storage;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Identifiable;

public abstract class TextFileRepository<T extends Identifiable> {

    private final Path file;
    private final ArrayList<T> records = new ArrayList<>();

    protected TextFileRepository(Path directory, String fileName) {
        this.file = directory.resolve(fileName);
        load();
    }

    protected abstract List<String> toFields(T entity);

    protected abstract T fromFields(List<String> fields, String location);

    protected abstract int expectedFieldCount();

    public ArrayList<T> findAll() {
        return new ArrayList<>(records);
    }

    public Optional<T> findById(String id) {
        for (T record : records) {
            if (record.getId().equals(id)) {
                return Optional.of(record);
            }
        }
        return Optional.empty();
    }

    public void add(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        if (findById(entity.getId()).isPresent()) {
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

    public void flush() {
        ArrayList<List<String>> fields = new ArrayList<>();
        for (T record : records) {
            fields.add(toFields(record));
        }
        FileStorage.writeRecords(file, fields);
    }

    private void load() {
        List<List<String>> fields = FileStorage.readRecords(file);
        for (int index = 0; index < fields.size(); index++) {
            List<String> record = fields.get(index);
            String location = file.getFileName() + " line " + (index + 1);
            if (record.size() != expectedFieldCount()) {
                throw new IllegalStateException("Invalid field count at " + location
                        + ": expected " + expectedFieldCount() + ", found " + record.size());
            }
            records.add(fromFields(record, location));
        }
    }
}
