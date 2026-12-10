package model;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public final class DomainValidation {
    private DomainValidation() {
    }

    public static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " is required");
        }
        return value.trim();  }

    public static String requireDate(String value, String fieldName) {
        String date = requireText(value, fieldName);
        try {
            LocalDate.parse(date);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException(
                    fieldName + " must use ISO format yyyy-MM-dd: " + date);
        }
        return date;
    }

    public static double requirePositive(String value, String fieldName) {
        double number = requireNumber(value, fieldName);
        if (number <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than zero");
        }
        return number;
    }

    public static double requirePositive(double value, String fieldName) {
        if (!Double.isFinite(value) || value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than zero");
        }
        return value;
    }

    public static double requireNumber(String value, String fieldName) {
        double number;
        try {
            number = Double.parseDouble(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " must be a number: " + value);
        }
        if (!Double.isFinite(number)) {
            throw new IllegalArgumentException(fieldName + " must be a finite number");
        }
        return number;
    }

    public static double requireInRange(double value, double minimum, double maximum, String fieldName) {
        if (!Double.isFinite(value) || value < minimum || value > maximum) {
            throw new IllegalArgumentException(
                    fieldName + " must be between " + minimum + " and " + maximum);
        }
        return value;
    }

   public static boolean isValidEquipmentId(String id) {
        return id != null && id.matches("EQ-[A-Za-z0-9-]{3,24}");
    }
    public static boolean isValidAnomalyId(String id) {
        return id != null && id.matches("AN-[A-Za-z0-9-]{3,24}");
    }
    public static boolean isValidInterventionId(String id) {
        return id != null && id.matches("INT-[A-Za-z0-9-]{3,24}");
    }

    public static boolean isValidReadingId(String id) {
        return id != null && id.matches("RD-[A-Za-z0-9-]{3,24}");
    }

    public static boolean isValidInstallationId(String id) {
        return id != null && id.matches("INS-[A-Za-z0-9-]{3,24}");
    }

    public static String requireAnomalyId(String id) {
        if (!isValidAnomalyId(id)) {
            throw new IllegalArgumentException("Invalid Anomaly ID");
        }
        return id;
    }
    public static String requireInterventionId(String id) {
        if (!isValidInterventionId(id)) {
            throw new IllegalArgumentException("Invalid Intervention ID");
        }
        return id;
    }
    public static String requireInstallationId(String id) {
        if (!isValidInstallationId(id)) {
            throw new IllegalArgumentException("Invalid Installation ID");
        }
        return id;
    }

    public static String requireEquipmentId(String id) {
        if (!isValidEquipmentId(id)) {
            throw new IllegalArgumentException("Invalid Equipment ID");
        }
        return id;
    }   


public static String requireReadingId(String id) {
    String value = DomainValidation.requireText(id, "Id");
    if (!DomainValidation.isValidReadingId(value)) {
        throw new IllegalArgumentException(
                "Invalid reading id (expected format RD-xxx): " + value);
    }
    return value;
}

public static int requireValidPhases(int phases) {
    if (phases != 1 && phases != 3) {
        throw new IllegalArgumentException("Phases must be 1 or 3");
    }
    return phases;
}

}