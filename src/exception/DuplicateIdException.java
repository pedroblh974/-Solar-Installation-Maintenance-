package exception;

public class DuplicateIdException extends SolarException {
//Creates a new DuplicateIdException object.
    public DuplicateIdException(String id) {
        super("Duplicate id: " + id);
    }
}
