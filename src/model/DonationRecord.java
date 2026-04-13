package model;

import java.time.LocalDate;

public class DonationRecord extends Donation {
    private Donor donor;

    public DonationRecord(Donor donor, double amount, LocalDate date) {
        super(amount, date);
        this.donor = donor;
    }

    public Donor getDonor() {
        return donor;
    }

    @Override
    public String getInfo() {
        return donor.getName() + " donated " + amount + " on " + date;
    }
}