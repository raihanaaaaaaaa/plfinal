package utils;

import model.*;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    public static void save(List<DonationRecord> list) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
            for (DonationRecord r : list) {
                writer.write(r.getDonor().getName() + "," +
                        r.getDonor().getEmail() + "," +
                        r.getAmount() + "," +
                        r.getDate());
                writer.newLine();
            }
            System.out.println("Saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    public static List<DonationRecord> load() {
        List<DonationRecord> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                Donor donor = new Donor(parts[0], parts[1]);
                double amount = Double.parseDouble(parts[2]);
                LocalDate date = LocalDate.parse(parts[3]);

                list.add(new DonationRecord(donor, amount, date));
            }

        } catch (IOException e) {
            System.out.println("No file found, starting fresh");
        }

        return list;
    }

    public static void exportCSV(List<DonationRecord> list) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("export.csv"))) {

            writer.write("Name,Email,Amount,Date");
            writer.newLine();

            for (DonationRecord r : list) {
                writer.write(r.getDonor().getName() + "," +
                        r.getDonor().getEmail() + "," +
                        r.getAmount() + "," +
                        r.getDate());
                writer.newLine();
            }

            System.out.println("Exported to CSV!");

        } catch (IOException e) {
            System.out.println("Error exporting CSV");
        }
    }
}