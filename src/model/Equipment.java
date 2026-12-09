
package model;

public abstract class Equipment implements Identifiable {

    protected String id;
<<<<<<< HEAD
    protected String name;
=======
>>>>>>> recover-battery-work
    protected String installationId;
    protected boolean status;
    protected String lastMaintenanceDate;

<<<<<<< HEAD
    public Equipment(String id, String name, String installationId,
                     boolean status, String lastMaintenanceDate) {
        this.id = DomainValidation.requireEquipmentId(id);
        this.name = DomainValidation.requireText(name, "Name");
=======
    public Equipment(String id, String installationId,boolean status, String lastMaintenanceDate) {
        this.id = DomainValidation.requireEquipmentId(id);
>>>>>>> recover-battery-work
        this.installationId = DomainValidation.requireInstallationId(installationId);
        this.status = status;
        this.lastMaintenanceDate = DomainValidation.requireDate(lastMaintenanceDate, "Last Maintenance Date");
    }

    @Override
    public String getId() {
        return id;
    }

<<<<<<< HEAD
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = DomainValidation.requireText(name, "Name");
    }


=======
>>>>>>> recover-battery-work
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
