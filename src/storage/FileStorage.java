package storage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class FileStorage {

    private final Path directory;

    public FileStorage(Path directory) {
        this.directory = Objects.requireNonNull(directory, "directory")
                .toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.directory);
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Cannot create data directory: " + this.directory, exception);
        }
    }

    public ArrayList<ArrayList<String>> readRecords(String fileName) {
        List<List<String>> records = readRecords(resolve(fileName));
        ArrayList<ArrayList<String>> result = new ArrayList<>();
        for (List<String> record : records) {
            result.add(new ArrayList<>(record));
        }
        return result;
    }

    public void writeRecords(String fileName, ArrayList<ArrayList<String>> records) {
        ArrayList<List<String>> copy = new ArrayList<>();
        for (ArrayList<String> record : records) {
            copy.add(new ArrayList<>(record));
        }
        writeRecords(resolve(fileName), copy);
    }

    public static List<List<String>> readRecords(Path path) {
        Objects.requireNonNull(path, "path");
        ArrayList<List<String>> records = new ArrayList<>();
        Path file = path.toAbsolutePath().normalize();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                try {
                    records.add(TextCodec.decode(line, file.getFileName() + " line " + lineNumber));
                } catch (IllegalArgumentException exception) {
                    throw new IllegalStateException(
                            "Malformed record at " + file + " line " + lineNumber, exception);
                }
            }
        } catch (NoSuchFileException exception) {
            return records;
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot read data file: " + file, exception);
        }
        return records;
    }

    public static void writeRecords(Path path, List<List<String>> records) {
        LinkedHashMap<Path, List<List<String>>> files = new LinkedHashMap<>();
        files.put(Objects.requireNonNull(path, "path"), Objects.requireNonNull(records, "records"));
        writeAll(files);
    }

    public static void writeAll(Map<Path, List<List<String>>> files) {
        Objects.requireNonNull(files, "files");
        LinkedHashMap<Path, Path> temporaryFiles = new LinkedHashMap<>();
        try {
            for (Map.Entry<Path, List<List<String>>> entry : files.entrySet()) {
                Path target = entry.getKey().toAbsolutePath().normalize();
                Path parent = target.getParent();
                if (parent == null) {
                    throw new IllegalArgumentException("Data file must have a parent directory: " + target);
                }
                Files.createDirectories(parent);
                String prefix = target.getFileName().toString() + ".";
                while (prefix.length() < 3) {
                    prefix += "_";
                }
                Path temporary = Files.createTempFile(parent, prefix, ".tmp");
                temporaryFiles.put(target, temporary);
                try (BufferedWriter writer = Files.newBufferedWriter(temporary,
                        StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING,
                        StandardOpenOption.WRITE)) {
                    for (List<String> record : entry.getValue()) {
                        writer.write(TextCodec.encode(record));
                        writer.newLine();
                    }
                }
            }
            for (Map.Entry<Path, Path> entry : temporaryFiles.entrySet()) {
                move(entry.getValue(), entry.getKey());
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot write data files", exception);
        } finally {
            for (Path temporary : temporaryFiles.values()) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (IOException exception) {
                    throw new IllegalStateException(
                            "Cannot remove temporary storage file: " + temporary, exception);
                }
            }
        }
    }

    public static void requireFieldCount(ArrayList<String> fields, int expected, String location) {
        if (fields.size() != expected) {
            throw new IllegalStateException("Invalid field count at " + location + ": expected "
                    + expected + ", found " + fields.size());
        }
    }

    public static boolean parseBoolean(String text, String fieldName, String location) {
        if ("true".equalsIgnoreCase(text)) {
            return true;
        }
        if ("false".equalsIgnoreCase(text)) {
            return false;
        }
        throw new IllegalStateException("Invalid " + fieldName + " at " + location + ": " + text);
    }

    public static double parseDouble(String text, String fieldName, String location) {
        try {
            double value = Double.parseDouble(text);
            if (!Double.isFinite(value)) {
                throw new NumberFormatException("Value must be finite");
            }
            return value;
        } catch (NumberFormatException exception) {
            throw new IllegalStateException(
                    "Invalid " + fieldName + " at " + location + ": " + text, exception);
        }
    }

    public static int parseInt(String text, String fieldName, String location) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException exception) {
            throw new IllegalStateException(
                    "Invalid " + fieldName + " at " + location + ": " + text, exception);
        }
    }

    private Path resolve(String fileName) {
        Objects.requireNonNull(fileName, "fileName");
        Path file = directory.resolve(fileName).normalize();
        if (!directory.equals(file.getParent())) {
            throw new IllegalArgumentException("Invalid data file name: " + fileName);
        }
        return file;
    }

    private static void move(Path temporary, Path target) throws IOException {
        try {
            Files.move(temporary, target, StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException exception) {
            Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
