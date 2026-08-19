package com.eazybytes;

public class Guest {
    private String name;
    private final String nationalId;
    private int loyaltyPoints;

    public Guest(String name, String nationalId, int loyaltyPoints) {
        this.name = name;
        this.nationalId = nationalId;
        this.loyaltyPoints = loyaltyPoints;
    }

    public Guest(String name, String nationalId) {
        this.name = name;
        this.nationalId = nationalId;
        this.loyaltyPoints=0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNationalId() {
        return nationalId;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    public void earnPoints(int amount){
        if (amount < 0) {
            System.out.println("Loyalty points must be greater than zero");
            return;
        }
        loyaltyPoints += amount;
        System.out.println("Loyalty poits added successfuly");
    }

    public void redeemPoints (int amount){
        if (amount <= 0) {
            System.out.println("Insufficient Loyalty Points ");
        }
        loyaltyPoints -= amount;
        System.out.println("Poits redeemed succssfuly");
    }

    @Override
    public String toString() {
        return "Guest{" +
                "name                 = '" + name + '\'' +
                ", national ID     = '" + nationalId + '\'' +
                ", loyalty Points = " + loyaltyPoints +
                '}';
    }
}


