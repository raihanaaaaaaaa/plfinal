package main;

import model.*;
import service.DonationService;
import utils.*;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        DonationService service = new DonationService();

        // LOAD
        service.getAll().addAll(FileManager.load());

        while (true) {
            System.out.println("\n1. Add");
            System.out.println("2. View");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Save");
            System.out.println("6. Export CSV");
            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Name: ");
                String name = scanner.nextLine();

                if (!Validator.isNotEmpty(name)) {
                    System.out.println("Empty name!");
                    continue;
                }

                System.out.print("Email: ");
                String email = scanner.nextLine();

                if (!Validator.isValidEmail(email)) {
                    System.out.println("Invalid email!");
                    continue;
                }

                System.out.print("Amount: ");
                double amount = scanner.nextDouble();
                scanner.nextLine();

                Donor donor = new Donor(name, email);
                service.add(new DonationRecord(donor, amount, LocalDate.now()));

            } else if (choice == 2) {
                int i = 0;
                for (DonationRecord r : service.getAll()) {
                    System.out.println(i + ": " + r.getInfo());
                    i++;
                }

            } else if (choice == 3) {
                System.out.print("Index: ");
                int index = scanner.nextInt();
                scanner.nextLine();

                System.out.print("New name: ");
                String name = scanner.nextLine();

                System.out.print("New email: ");
                String email = scanner.nextLine();

                System.out.print("New amount: ");
                double amount = scanner.nextDouble();
                scanner.nextLine();

                Donor donor = new Donor(name, email);
                service.update(index, new DonationRecord(donor, amount, LocalDate.now()));

            } else if (choice == 4) {
                System.out.print("Index: ");
                int index = scanner.nextInt();
                service.delete(index);

            } else if (choice == 5) {
                FileManager.save(service.getAll());

            } else if (choice == 6) {
                FileManager.exportCSV(service.getAll());

            } else if (choice == 7) {
                break;
            }
        }
    }
}