package storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import exception.StorageException;

public final class FileStorage {
    private FileStorage() {
    }

    public static List<List<String>> readRecords(Path path) {
        if (!Files.exists(path)) {
            throw new StorageException("Missing data file: " + path.toAbsolutePath());
        }
        List<List<String>> records = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            for (int index = 0; index < lines.size(); index++) {
                String line = lines.get(index);
                String location = path.getFileName() + " line " + (index + 1);
                if (line.isBlank()) {
                    throw new StorageException("Blank record in " + location);
                }
                try {
                    records.add(TextCodec.decode(line, location));
                } catch (IllegalArgumentException exception) {
                    throw new StorageException("Malformed record in " + location + ": " + exception.getMessage(),
                            exception);
                }
            }
        } catch (IOException exception) {
            throw new StorageException("Cannot read " + path.toAbsolutePath(), exception);
        }
        return records;
    }

    public static void writeRecords(Path path, List<List<String>> records) {
        writeAll(Map.of(path, records));
    }

    public static void writeAll(Map<Path, List<List<String>>> files) {
        Map<Path, Path> temporaryFiles = new LinkedHashMap<>();
        try {
            for (Map.Entry<Path, List<List<String>>> entry : files.entrySet()) {
                Path target = entry.getKey();
                Path parent = target.toAbsolutePath().getParent();
                Files.createDirectories(parent);
                Path temporary = Files.createTempFile(parent, target.getFileName().toString(), ".tmp");
                temporaryFiles.put(target, temporary);
                List<String> lines = entry.getValue().stream().map(TextCodec::encode).toList();
                Files.write(temporary, lines, StandardCharsets.UTF_8);
            }
            for (Map.Entry<Path, Path> entry : temporaryFiles.entrySet()) {
                move(entry.getValue(), entry.getKey());
            }
        } catch (IOException exception) {
            throw new StorageException("Cannot write data files", exception);
        } finally {
            for (Path temporary : temporaryFiles.values()) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (IOException ignored) {
                }
            }
        }
    }

    private static void move(Path temporary, Path target) throws IOException {
        try {
            Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException exception) {
            Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
