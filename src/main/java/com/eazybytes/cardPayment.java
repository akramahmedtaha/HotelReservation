package com.eazybytes;

public class cardPayment extends Payment {

    private String cardType;
    private String lastFourDigits;

    public cardPayment(String paymentId, double amount, boolean idCompleted, String cardType, String lastFourDigits) {
        super(paymentId, amount, idCompleted);
        this.cardType = cardType;
        this.lastFourDigits = lastFourDigits;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public String getLastFourDigits() {
        return lastFourDigits;
    }

    public void setLastFourDigits(String lastFourDigits) {
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public double calculateFees() {
        return getAmount()*(2.5/100);
    }

    @Override
    public String getPaymentMethod() {
        return "Card";
    }
}
