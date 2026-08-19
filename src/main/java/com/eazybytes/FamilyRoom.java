package com.eazybytes;

public class FamilyRoom extends Room{
    private int childCount;
    private  final double CHILD_FEE=100;

    public FamilyRoom(int roomNumber, double baseRate, int childCount) {
        super(roomNumber, baseRate);
        this.childCount = childCount;
    }

    @Override
    public double calculateNightlyRate() {
        return getBaseRate()+getMealPlans().getMealPrice()+(childCount*CHILD_FEE);
    }

    @Override
    public String getRoomCategory() {
        return "Family";
    }
}
