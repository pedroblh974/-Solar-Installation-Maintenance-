<<<<<<< HEAD
package model;
public class Equipment {
=======

public abstract class Equipment {
>>>>>>> fb6ccfd157d501c0da3cdb7a4e9391d135aa539b

    protected String id;
    protected String name;
    protected String model;
    protected String installationId;
    protected boolean status;
    protected String lastMaintenanceDate;

    public Equipment(String id, String name, String model,String installationId,boolean status,String lastMaintenanceDate) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.installationId = installationId;
        this.status = status;
        this.lastMaintenanceDate = lastMaintenanceDate;
    }
    @override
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

