package service;

import java.util.ArrayList;
import model.Installation;
import repository.InstallationRepository;

public class InstallationService {
    private InstallationRepository repository;

//Creates a new InstallationService object.
    public InstallationService(InstallationRepository repository) {
        this.repository = repository;
    }

//Adds a new installation.
    public void addInstallation(Installation installation) {
        if (installation != null && installation.isCapacityValid()) {
            repository.addInstallation(installation);
            System.out.println("Installation added.");
        } else {
            System.out.println("Invalid installation.");
        }
    }

//Gets the values stored in this object.
    public Installation getInstallationById(String id) {
        return repository.getInstallationById(id);
    }

    public ArrayList<Installation> getAllInstallations() {
        return repository.getAllInstallations();
    }

//Removes an installation using its ID.
    public void removeInstallationById(String id) {
        Installation installation = repository.getInstallationById(id);
        if (installation != null) {
            repository.removeInstallationById(id);
            System.out.println("Installation removed.");
        } else {
            System.out.println("Installation not found.");
        }
    }

//Activates the installation.
public void activateInstallation(String id) {
        Installation installation = repository.getInstallationById(id);
        if (installation != null) {
            installation.activateInstallation();
            repository.saveChanges();
            System.out.println("Installation activated.");
        } else {
            System.out.println("Installation not found.");
        }
    }

//Deactivates the installation.
    public void desactivateInstallation(String id) {
        Installation installation = repository.getInstallationById(id);
        if (installation != null) {
            installation.desactivateInstallation();
            repository.saveChanges();
            System.out.println("Installation desactivated.");
        } else {
            System.out.println("Installation not found.");
        }
    }

}