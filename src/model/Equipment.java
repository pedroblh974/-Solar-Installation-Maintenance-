package model;

public abstract class Equipment implements Identifiable {

    protected String id;
    protected String name;
    protected String model;
    protected String installationId;
    protected boolean status;
    protected String lastMaintenanceDate;

    public Equipment(String id, String name, String model, String installationId, boolean status, String lastMaintenanceDate) {
        this.id = DomainValidation.requireText(id, "Equipment ID");
        this.name = name;
        this.model = model;
        this.installationId = installationId;
        this.status = status;
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getModel() {
        return model;
    }

    public String getInstallationId() {
        return installationId;
    }

    public boolean isStatus() {
        return status;
    }

    public String getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setLastMaintenanceDate(String lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }
}
