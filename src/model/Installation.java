package model;

public class Installation implements Identifiable {

    private String id;
    private String name;
    private double capacity;
    private String location;
    private boolean status;

    // Creates a new Installation object.
    public Installation(String id, String name, double capacity, String location) {
        this.id = DomainValidation.requireInstallationId(id);
        this.name = DomainValidation.requireText(name, "Name");
        this.capacity = DomainValidation.requirePositive(capacity, "Capacity");
        this.location = DomainValidation.requireText(location, "Location");
        this.status = false;
    }

    @Override
    // Gets the values stored in this object.
    public String getId() {
        return id;
    }

    // Sets the values stored in this object.
    public void setId(String id) {
        this.id = DomainValidation.requireInstallationId(id);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = DomainValidation.requireText(name, "Name");
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = DomainValidation.requirePositive(capacity, "Capacity");
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = DomainValidation.requireText(location, "Location");
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    // Activates the installation.
    public void activateInstallation() {
        this.status = true;
    }

    // Deactivates the installation.
    public void desactivateInstallation() {
        this.status = false;
    }

    public boolean isCapacityValid() {
        return this.capacity > 0;
    }

    public boolean isStatus() {
        return status;
    }
}
