package com.eazybytes;

public abstract class Payment {
    private  final String  PaymentId;
    private double amount;
    private boolean idCompleted;

    public Payment(String paymentId, double amount, boolean idCompleted) {
        PaymentId = paymentId;
        this.amount = amount;
        this.idCompleted = idCompleted;
    }

    public String getPaymentId() {
        return PaymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isIdCompleted() {
        return idCompleted;
    }

    public void setIdCompleted(boolean idCompleted) {
        this.idCompleted = idCompleted;
    }
    public abstract double calculateFees();

    public abstract String getPaymentMethod();

}
