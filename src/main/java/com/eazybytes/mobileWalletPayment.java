package com.eazybytes;

public class mobileWalletPayment extends Payment {

    private final  double FEE_RATE = 0.01;
    private final double MAX_FEE = 20;
    private String provider;
    private String phoneNumber;

    public mobileWalletPayment(String paymentId, double amount, boolean idCompleted, String provider, String phoneNumber) {
        super(paymentId, amount, idCompleted);
        this.provider = provider;
        this.phoneNumber = phoneNumber;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public double calculateFees() {
        return Math.min(getAmount()*FEE_RATE, MAX_FEE);

    }

    @Override
    public String getPaymentMethod() {
        return "MobileWallet";
    }
}
