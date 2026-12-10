package exception;

public class UnknownAnomalyException extends SolarException {
//Creates a new UnknownAnomalyException object.
    public UnknownAnomalyException(String id) {
        super("Unknown anomaly id: " + id);
    }
}
