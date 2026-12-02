package exception;

public class UnknownInstallationException extends SolarException {
    public UnknownInstallationException(String id) {
        super("Unknown installation id: " + id);
    }
}
