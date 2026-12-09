
package model;

public abstract class Equipment implements Identifiable {

    protected String id;
    protected String name;
    protected String model;
    protected String installationId;
    protected boolean status;
    protected String lastMaintenanceDate;

    public Equipment(String id, String name, String model, String installationId,
                     boolean status, String lastMaintenanceDate) {
        this.id = DomainValidation.requireEquipmentId(id);
        this.name = DomainValidation.requireText(name, "Name");
        this.model = DomainValidation.requireText(model, "Model");
        this.installationId = DomainValidation.requireInstallationId(installationId);
        this.status = status;
        this.lastMaintenanceDate = DomainValidation.requireDate(lastMaintenanceDate, "Last Maintenance Date");
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = DomainValidation.requireText(name, "Name");
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = DomainValidation.requireText(model, "Model");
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
        this.lastMaintenanceDate = DomainValidation.requireDate(lastMaintenanceDate, "Last Maintenance Date");
    }
}
