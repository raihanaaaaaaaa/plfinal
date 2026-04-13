package service;

import model.DonationRecord;
import java.util.ArrayList;
import java.util.List;

public class DonationService {

    private List<DonationRecord> records = new ArrayList<>();

    public void add(DonationRecord record) {
        records.add(record);
    }

    public List<DonationRecord> getAll() {
        return records;
    }

    public void update(int index, DonationRecord newRecord) {
        if (index >= 0 && index < records.size()) {
            records.set(index, newRecord);
        } else {
            System.out.println("Invalid index!");
        }
    }

    public void delete(int index) {
        if (index >= 0 && index < records.size()) {
            records.remove(index);
        } else {
            System.out.println("Invalid index!");
        }
    }
}