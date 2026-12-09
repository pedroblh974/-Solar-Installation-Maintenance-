
package model;

public abstract class Equipment implements Identifiable {

    protected String id;
    protected String installationId;
    protected boolean status;
    protected String lastMaintenanceDate;

    public Equipment(String id, String installationId,
                     boolean status, String lastMaintenanceDate) {
        this.id = DomainValidation.requireEquipmentId(id);
        this.installationId = DomainValidation.requireInstallationId(installationId);
        this.status = status;
        this.lastMaintenanceDate = DomainValidation.requireDate(lastMaintenanceDate, "Last Maintenance Date");
    }

    @Override
    public String getId() {
        return id;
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
