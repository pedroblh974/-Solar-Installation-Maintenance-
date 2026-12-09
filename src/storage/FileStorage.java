package storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Objects;

public final class FileStorage {

    private final Path directory;

    public FileStorage(Path directory) {
        this.directory = Objects.requireNonNull(directory, "directory").toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.directory);
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Failed to create data directory: " + this.directory, exception);
        }
    }

    public ArrayList<ArrayList<String>> readRecords(String fileName) {
        Path file = resolve(fileName);
        ArrayList<ArrayList<String>> records = new ArrayList<>();
        if (!Files.exists(file)) {
            return records;
        }

        try {
            ArrayList<String> lines = new ArrayList<>(
                    Files.readAllLines(file, StandardCharsets.UTF_8));
            for (int i = 0; i < lines.size(); i++) {
                try {
                    records.add(decode(lines.get(i)));
                } catch (IllegalArgumentException exception) {
                    throw new IllegalStateException(
                            "Invalid stored record at " + file + " line " + (i + 1),
                            exception);
                }
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to read " + file, exception);
        }
        return records;
    }

    public void writeRecords(String fileName, ArrayList<ArrayList<String>> records) {
        Path file = resolve(fileName);
        ArrayList<String> lines = new ArrayList<>();
        for (ArrayList<String> record : records) {
            lines.add(encode(record));
        }

        Path temporaryFile = file.resolveSibling(file.getFileName() + ".tmp");
        try {
            Files.write(temporaryFile, lines, StandardCharsets.UTF_8);
            try {
                Files.move(temporaryFile, file, StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(temporaryFile, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            try {
                Files.deleteIfExists(temporaryFile);
            } catch (IOException cleanupException) {
                exception.addSuppressed(cleanupException);
            }
            throw new IllegalStateException("Failed to write " + file, exception);
        }
    }

    public static void requireFieldCount(ArrayList<String> fields, int expected,
            String location) {
        if (fields.size() != expected) {
            throw new IllegalStateException("Invalid field count at " + location
                    + ": expected " + expected + ", found " + fields.size());
        }
    }

    public static boolean parseBoolean(String text, String fieldName, String location) {
        if ("true".equalsIgnoreCase(text)) {
            return true;
        }
        if ("false".equalsIgnoreCase(text)) {
            return false;
        }
        throw new IllegalStateException(
                "Invalid " + fieldName + " at " + location + ": " + text);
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
        if (!file.getParent().equals(directory)) {
            throw new IllegalArgumentException("Invalid data file name: " + fileName);
        }
        return file;
    }

    private static String encode(ArrayList<String> fields) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < fields.size(); i++) {
            if (i > 0) {
                line.append('|');
            }
            String field = Objects.requireNonNull(fields.get(i), "stored field");
            line.append(field.replace("\\", "\\\\")
                    .replace("|", "\\|")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r"));
        }
        return line.toString();
    }

    private static ArrayList<String> decode(String line) {
        ArrayList<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean escaped = false;
        for (int i = 0; i < line.length(); i++) {
            char character = line.charAt(i);
            if (escaped) {
                switch (character) {
                    case '\\':
                        field.append('\\');
                        break;
                    case '|':
                        field.append('|');
                        break;
                    case 'n':
                        field.append('\n');
                        break;
                    case 'r':
                        field.append('\r');
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid escape sequence: \\"
                                + character);
                }
                escaped = false;
            } else if (character == '\\') {
                escaped = true;
            } else if (character == '|') {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(character);
            }
        }
        if (escaped) {
            throw new IllegalArgumentException("Incomplete escape sequence");
        }
        fields.add(field.toString());
        return fields;
    }
}
