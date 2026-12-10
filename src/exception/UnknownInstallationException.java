package exception;

public class UnknownInstallationException extends SolarException {
//Creates a new UnknownInstallationException object.
    public UnknownInstallationException(String id) {
        super("Unknown installation id: " + id);
    }
}
