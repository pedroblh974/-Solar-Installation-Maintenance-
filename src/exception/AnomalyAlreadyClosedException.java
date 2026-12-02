package exception;

public class AnomalyAlreadyClosedException extends SolarException {
    public AnomalyAlreadyClosedException(String id) {
        super("Anomaly already closed: " + id);
    }
}
