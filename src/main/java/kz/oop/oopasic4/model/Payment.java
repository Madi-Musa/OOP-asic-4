package kz.oop.oopasic4.model;

import java.sql.Timestamp;

public class Payment {
    private int id;
    private int commuterId;
    private int tripId;
    private double amount;
    private Timestamp paymentTime;

    public Payment(int id, int commuterId, int tripId, double amount, Timestamp paymentTime) {
        this.id = id;
        this.commuterId = commuterId;
        this.tripId = tripId;
        this.amount = amount;
        this.paymentTime = paymentTime;
    }

    public int getId() { return id; }
    public int getCommuterId() { return commuterId; }
    public int getTripId() { return tripId; }
    public double getAmount() { return amount; }
    public Timestamp getPaymentTime() { return paymentTime; }
}
