package ui;

import exception.SolarException;
import java.util.Collection;
import java.util.Scanner;

import model.DomainValidation;
import model.Installation;
import service.InstallationService;

public class InstallationMenu {

    private final Scanner scanner;
    private final InstallationService installationService;

    // Creates a new InstallationMenu object.
    public InstallationMenu(Scanner scanner, InstallationService installationService) {
        this.scanner = scanner;
        this.installationService = installationService;
    }

    // Runs this menu.
    public void run() {
        boolean back = false;
        while (!back) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addInstallation();
                        break;
                    case "2":
                        findInstallationById();
                        break;
                    case "3":
                        printInstallations(installationService.getAllInstallations());
                        break;
                    case "4":
                        removeInstallation();
                        break;
                    case "5":
                        activateInstallation();
                        break;
                    case "6":
                        deactivateInstallation();
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (SolarException | IllegalArgumentException exception) {
                System.out.println("Error: " + exception.getMessage());
            } catch (RuntimeException exception) {
                System.out.println("Unexpected error: " + exception);
                exception.printStackTrace();
            }
        }
    }

    // Shows the menu options.
    private void printMenu() {
        System.out.println();
        System.out.println("=== Installations ===");
        System.out.println("1. Add an installation");
        System.out.println("2. Find an installation by id");
        System.out.println("3. List all installations");
        System.out.println("4. Remove an installation");
        System.out.println("5. Activate an installation");
        System.out.println("6. Deactivate an installation");
        System.out.println("0. Back");
        System.out.print("Your choice: ");
    }

    // Adds a new installation.
    private void addInstallation() {
        String id = askInstallationId();
        String name = ask("Installation name");
        double capacity = askCapacity();
        String location = ask("Installation location");

        Installation installation = new Installation(id, name, capacity, location);
        installationService.addInstallation(installation);
    }

    // Finds or returns installation by id.
    private void findInstallationById() {
        String id = ask("Installation id (INS-...)");
        System.out.println(format(installationService.getInstallationById(id)));
    }

    // Removes installation.
    private void removeInstallation() {
        String id = ask("Installation id (INS-...)");
        installationService.removeInstallationById(id);
    }

    // Activates the installation.
    private void activateInstallation() {
        String id = ask("Installation id (INS-...)");
        installationService.activateInstallation(id);
    }

    // Deactivates the installation.
    private void deactivateInstallation() {
        String id = ask("Installation id (INS-...)");
        installationService.desactivateInstallation(id);
    }

    // Shows the installation list.
    private void printInstallations(Collection<Installation> installations) {
        if (installations.isEmpty()) {
            System.out.println("No installations found.");
            return;
        }
        for (Installation installation : installations) {
            System.out.println(format(installation));
        }
    }

    // Formats the value for display.
    private String format(Installation installation) {
        return installation.getId() + ": " + installation.getName()
                + ", Capacity: " + installation.getCapacity()
                + ", Location: " + installation.getLocation()
                + ", Status: " + installation.isStatus();
    }

    // Asks the user for installation id.
    private String askInstallationId() {
        while (true) {
            String id = ask("Installation id (INS-...)");
            if (!DomainValidation.isValidInstallationId(id)) {
                System.out.println("Invalid installation id (expected format INS-xxx), try again.");
                continue;
            }
            boolean exists;
            try {
                installationService.getInstallationById(id);
                exists = true;
            } catch (SolarException exception) {
                exists = false;
            }
            if (exists) {
                System.out.println("Installation id already exists, try again.");
                continue;
            }
            return id;
        }
    }

    // Asks the user for capacity.
    private double askCapacity() {
        while (true) {
            String input = ask("Installation capacity");
            try {
                double capacity = Double.parseDouble(input);
                if (capacity > 0) {
                    return capacity;
                }
                System.out.println("Capacity must be greater than 0, try again.");
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number, try again.");
            }
        }
    }

    // Asks the user to enter a value.
    private String ask(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }
}