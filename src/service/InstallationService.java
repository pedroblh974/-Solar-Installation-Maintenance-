package service;

import java.util.ArrayList;
import model.Installation;
import repository.InstallationRepository;

public class InstallationService {
    private InstallationRepository repository;

    public InstallationService(InstallationRepository repository) {
        this.repository = repository;
    }

    public void addInstallation(Installation installation) {
        if (installation != null && installation.isCapacityValid()) {
            repository.addInstallation(installation);
            System.out.println("Installation added.");
        } else {
            System.out.println("Invalid installation.");
        }
    }

    public Installation getInstallationById(String id) {
        return repository.getInstallationById(id);
    }

    public ArrayList<Installation> getAllInstallations() {
        return repository.getAllInstallations();
    }

    public void removeInstallationById(String id) {
        Installation installation = repository.getInstallationById(id);
        if (installation != null) {
            repository.removeInstallationById(id);
            System.out.println("Installation removed.");
        } else {
            System.out.println("Installation not found.");
        }
    }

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