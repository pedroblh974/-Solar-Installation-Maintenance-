package exception;

public class AnomalyAlreadyClosedException extends SolarException {
//Creates a new AnomalyAlreadyClosedException object.
    public AnomalyAlreadyClosedException(String id) {
        super("Anomaly already closed: " + id);
    }
}
