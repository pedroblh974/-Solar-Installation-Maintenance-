
package model;

public abstract class Equipment implements Identifiable {

    protected String id;
    protected String name;
    protected String installationId;
    protected boolean status;
    protected String lastMaintenanceDate;


//Creates a new Equipment object.
    public Equipment(String id, String name, String installationId,
                     boolean status, String lastMaintenanceDate) {
        this.id = DomainValidation.requireEquipmentId(id);
        this.name = DomainValidation.requireText(name, "Name");
        this.installationId = DomainValidation.requireInstallationId(installationId);
        this.status = status;
        this.lastMaintenanceDate = DomainValidation.requireDate(lastMaintenanceDate, "Last Maintenance Date");
    }

    @Override
//Gets the values stored in this object.
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

//Sets the values stored in this object.
    public void setName(String name) {
        this.name = DomainValidation.requireText(name, "Name");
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
