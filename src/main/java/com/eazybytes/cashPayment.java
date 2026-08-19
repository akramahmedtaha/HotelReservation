package com.eazybytes;

public class cashPayment extends Payment {

    public cashPayment(String paymentId, double amount, boolean idCompleted) {
        super(paymentId, amount, idCompleted);
    }

    @Override
    public double calculateFees() {
        return 0;
    }

    @Override
    public String getPaymentMethod() {
        return "Cash";
    }
}
