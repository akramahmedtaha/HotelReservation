package com.eazybytes;

public class StandardRoom extends Room{

    public StandardRoom(int roomNumber, double baseRate) {
        super(roomNumber, baseRate);
    }

    @Override
    public double calculateNightlyRate() {
        return getBaseRate()+getMealPlans().getMealPrice();
    }

    @Override
    public String getRoomCategory() {
        return "Standard";
    }

}
