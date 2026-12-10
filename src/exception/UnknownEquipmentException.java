package exception;

public class UnknownEquipmentException extends SolarException {
//Creates a new UnknownEquipmentException object.
    public UnknownEquipmentException(String id) {
        super("Unknown equipment id: " + id);
    }
}
