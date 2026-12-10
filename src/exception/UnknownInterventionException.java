package exception;

public class UnknownInterventionException extends SolarException {
    // Creates a new UnknownInterventionException object.
    public UnknownInterventionException(String id) {
        super("Unknown intervention id: " + id);
    }
}
