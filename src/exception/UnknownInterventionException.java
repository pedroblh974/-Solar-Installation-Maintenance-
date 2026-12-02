package exception;

public class UnknownInterventionException extends SolarException {
    public UnknownInterventionException(String id) {
        super("Unknown intervention id: " + id);
    }
}
