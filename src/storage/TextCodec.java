package storage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class TextCodec {


//Creates a new TextCodec object.
    private TextCodec() {
    }

//Converts the value into a text format.
    public static String encode(List<String> fields) {
        Objects.requireNonNull(fields, "fields");
        StringBuilder record = new StringBuilder();
        for (int index = 0; index < fields.size(); index++) {
            if (index > 0) {
                record.append('|');
            }
            String field = Objects.requireNonNull(fields.get(index),
                    "field " + index + " cannot be null");
            record.append(field.replace("\\", "\\\\")
                    .replace("|", "\\|")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r"));
        }
        return record.toString();
    }

//Reads a value from its text format.
    public static List<String> decode(String record, String location) {
        Objects.requireNonNull(record, "record");
        ArrayList<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean escaped = false;
        for (int index = 0; index < record.length(); index++) {
            char current = record.charAt(index);
            if (escaped) {
                switch (current) {
                    case '\\' -> field.append('\\');
                    case '|' -> field.append('|');
                    case 'n' -> field.append('\n');
                    case 'r' -> field.append('\r');
                    default -> throw new IllegalArgumentException(
                            "Invalid escape sequence in " + location + ": \\" + current);
                }
                escaped = false;
            } else if (current == '\\') {
                escaped = true;
            } else if (current == '|') {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(current);
            }
        }
        if (escaped) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Incomplete escape sequence in " + location);
        }
        fields.add(field.toString());
        return fields;
    }
}
