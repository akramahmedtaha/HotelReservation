package com.eazybytes;

public class SuiteRoom extends  Room{
    private double luxuryFactor;

    public SuiteRoom(int roomNumber, double baseRate, double luxuryFactor) {
        super(roomNumber, baseRate);
        this.luxuryFactor = luxuryFactor;
    }


    @Override
    public double calculateNightlyRate() {
        return (getBaseRate()*luxuryFactor)+getMealPlans().getMealPrice();
    }

    @Override
    public String getRoomCategory() {
        return "Suite";
    }
}
