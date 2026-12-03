package model;

public class Installation {

    private String id;
    private String name;
    private double capacity;
    private String location;
    private boolean status;

<<<<<<< HEAD
    public Installation(String id, String name, double capacity, String location) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.location = location;
        this.status = false;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCapacity() {
        return capacity;
    }

    public String getLocation() {
        return location;
    }
=======
  public Installation(String id, String name, double capacity, String location) {
    this.id = id;
    this.name = name;
    this.capacity = capacity;
    this.location = location;
    this.status = false;
  }
  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }

  public double getCapacity() {
    return capacity;
  }
  public void setCapacity(double capacity) {
    this.capacity = capacity;
  }

  public String getLocation() {
    return location;
  }
  public void setLocation(String location) {
    this.location = location;
  }

  public boolean isStatus() {
    return status;
  }
  public void setStatus(boolean status) {
    this.status = status;
  }
 
  public void activateInstallation() {
   this.status = true;
  }

  public void desactivateInstallation() {
    this.status = false;
  }

  public boolean isCapacityValid(){
    return this.capacity > 0;
  }

} 
>>>>>>> fb6ccfd157d501c0da3cdb7a4e9391d135aa539b

    public boolean isStatus() {
        return status;
    }
}
