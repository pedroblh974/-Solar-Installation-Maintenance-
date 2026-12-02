package exception;

public class DuplicateIdException extends SolarException {
    public DuplicateIdException(String id) {
        super("Duplicate id: " + id);
    }
}
