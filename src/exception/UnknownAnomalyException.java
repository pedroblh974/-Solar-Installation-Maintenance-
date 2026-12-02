package exception;

public class UnknownAnomalyException extends SolarException {
    public UnknownAnomalyException(String id) {
        super("Unknown anomaly id: " + id);
    }
}
