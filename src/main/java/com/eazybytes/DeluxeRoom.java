package com.eazybytes;

public class DeluxeRoom extends Room{
    private final double servicCharges;

    public DeluxeRoom(int roomNumber, double baseRate, double servicCharges) {
        super(roomNumber, baseRate);
        this.servicCharges = servicCharges;
    }

    @Override
    public double calculateNightlyRate() {
        return getBaseRate()+getMealPlans().getMealPrice() +servicCharges;
    }

    @Override
    public String getRoomCategory() {
        return "Deluxe";
    }
}
