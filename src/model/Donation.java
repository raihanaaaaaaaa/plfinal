package model;

import java.time.LocalDate;

public class Donation {
    protected double amount;
    protected LocalDate date;

    public Donation(double amount, LocalDate date) {
        this.amount = amount;
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getInfo() {
        return "Donation: " + amount;
    }
}