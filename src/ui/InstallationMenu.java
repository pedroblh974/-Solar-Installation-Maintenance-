package ui;

import java.util.Scanner;
import model.Installation;
import service.InstallationService;

public class InstallationMenu{

    public static void display(InstallationService service) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        while (choice != 0) {
            System.out.println("Installation Menu:");
            System.out.println("1. Add Installation");
            System.out.println("2. Search Installation");
            System.out.println("3. Display all Installations");
            System.out.println("4. Remove Installation");
            System.out.println("5. Activate Installation");
            System.out.println("6. Desactivate Installation");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("Enter Installation ID: ");
                String id = sc.nextLine();
                System.out.println("Enter Installation Name: ");
                String name = sc.nextLine();
                System.out.println("Enter Installation Capacity: ");
                double capacity = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter Installation Location: ");
                String location = sc.nextLine();

                Installation installation = new Installation(id, name, capacity, location);
                service.addInstallation(installation);

            } else if (choice == 2) {
                System.out.println("Enter Installation ID to search: ");
                String id = sc.nextLine();
                Installation installation = service.getInstallationById(id);
                if (installation != null) {
                System.out.println("Installation found: " + installation.getId() + ": " + installation.getName() + ", Capacity: " + installation.getCapacity() + ", Location: " + installation.getLocation() +",Status:" + installation.isStatus());
                } else {
                    System.out.println("Installation not found.");
                }

            } else if (choice == 3) {
                if (service.getAllInstallations().isEmpty()) {
                    System.out.println("No installations found.");
                } else {
                    System.out.println("All Installations:");
                    for (Installation installation : service.getAllInstallations()) {
                        System.out.println(installation.getId() + ": " + installation.getName() + ", Capacity: " + installation.getCapacity() + ", Location: " + installation.getLocation() +",Status:" + installation.isStatus() );
                    }
                }

            } else if (choice == 4) {
                System.out.println("Enter Installation ID to remove: ");
                String id = sc.nextLine();
                service.removeInstallationById(id);

            } else if (choice == 5) {
                System.out.println("Enter Installation ID to activate: ");
                String id = sc.nextLine();
                service.activateInstallation(id);
            }
            
            else if (choice == 6) {
                System.out.println("Enter Installation ID to desactivate: ");
                String id = sc.nextLine();
                service.desactivateInstallation(id);
            }

            else if (choice != 0) {
                System.out.println("Invalid choice. Try again.");
            }
            sc.close();
}
    }
}