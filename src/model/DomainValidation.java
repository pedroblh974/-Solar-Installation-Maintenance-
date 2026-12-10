package model;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public final class DomainValidation {
//Creates a new DomainValidation object.
    private DomainValidation() {
    }

//Checks that the text is not empty.
    public static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(fieldName + " is required");
        }
        return value.trim();  }

//Checks that the date is valid.
    public static String requireDate(String value, String fieldName) {
        String date = requireText(value, fieldName);
        try {
            LocalDate.parse(date);
        } catch (DateTimeParseException exception) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(
                    fieldName + " must use ISO format yyyy-MM-dd: " + date);
        }
        return date;
    }

//Checks that the value is positive.
    public static double requirePositive(String value, String fieldName) {
        double number = requireNumber(value, fieldName);
        if (number <= 0) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(fieldName + " must be greater than zero");
        }
        return number;
    }

//Checks that the value is positive.
    public static double requirePositive(double value, String fieldName) {
        if (!Double.isFinite(value) || value <= 0) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(fieldName + " must be greater than zero");
        }
        return value;
    }

//Checks that the value is a number.
    public static double requireNumber(String value, String fieldName) {
        double number;
        try {
            number = Double.parseDouble(value);
        } catch (NumberFormatException exception) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(fieldName + " must be a number: " + value);
        }
        if (!Double.isFinite(number)) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(fieldName + " must be a finite number");
        }
        return number;
    }

//Checks that the value is within the allowed range.
    public static double requireInRange(double value, double minimum, double maximum, String fieldName) {
        if (!Double.isFinite(value) || value < minimum || value > maximum) {
//Handles illegal argument exception.
            throw new IllegalArgumentException(
                    fieldName + " must be between " + minimum + " and " + maximum);
        }
        return value;
    }

//Gets the values stored in this object.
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

//Checks that  anomaly id is valid.
    public static String requireAnomalyId(String id) {
        if (!isValidAnomalyId(id)) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Invalid Anomaly ID");
        }
        return id;
    }
//Checks that  intervention id is valid.
    public static String requireInterventionId(String id) {
        if (!isValidInterventionId(id)) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Invalid Intervention ID");
        }
        return id;
    }
//Checks that  installation id is valid.
    public static String requireInstallationId(String id) {
        if (!isValidInstallationId(id)) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Invalid Installation ID");
        }
        return id;
    }

//Checks that  equipment id is valid.
    public static String requireEquipmentId(String id) {
        if (!isValidEquipmentId(id)) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Invalid Equipment ID");
        }
        return id;
    }   


//Checks that  reading id is valid.
public static String requireReadingId(String id) {
    String value = DomainValidation.requireText(id, "Id");
    if (!DomainValidation.isValidReadingId(value)) {
//Handles illegal argument exception.
        throw new IllegalArgumentException(
                "Invalid reading id (expected format RD-xxx): " + value);
    }
    return value;
}

//Checks that the number of phases is valid.
public static int requireValidPhases(int phases) {
    if (phases != 1 && phases != 3) {
//Handles illegal argument exception.
        throw new IllegalArgumentException("Phases must be 1 or 3");
    }
    return phases;
}

}