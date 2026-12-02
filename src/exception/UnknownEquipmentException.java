package exception;

public class UnknownEquipmentException extends SolarException {
    public UnknownEquipmentException(String id) {
        super("Unknown equipment id: " + id);
    }
}
