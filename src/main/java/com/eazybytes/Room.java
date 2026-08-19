package com.eazybytes;

public abstract class Room {
    private  final int roomNumber;
    private double baseRate;
    private  String guestName;
    private RoomState roomState;
    private MealPlans mealPlans;

    public Room(int roomNumber, double baseRate, String guestName, RoomState roomState, MealPlans mealPlans) {
        this.roomNumber = roomNumber;
        this.baseRate = baseRate;
        this.guestName = guestName;
        this.roomState = roomState;
        this.mealPlans = mealPlans;
    }

    public Room(int roomNumber, double baseRate) {
        this.roomNumber = roomNumber;
        this.baseRate = baseRate;
        this.guestName="None";
        this.mealPlans=MealPlans.NONE;
        this.roomState=RoomState.AVAILABLE;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public void setBaseRate(double baseRate) {
        this.baseRate = baseRate;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public RoomState getRoomState() {
        return roomState;
    }

    public void setRoomState(RoomState roomState) {
        this.roomState = roomState;
    }

    public MealPlans getMealPlans() {
        return mealPlans;
    }

    public void setMealPlans(MealPlans mealPlans) {
        this.mealPlans = mealPlans;
    }

    public abstract double calculateNightlyRate();

    public  abstract String getRoomCategory();

    @Override
    public String toString() {
        return "Room{" +
                " Room Number = " + roomNumber +
                ", Base Rate         = " + baseRate +
                ", Guest Name    = '" + guestName + '\'' +
                ", Room State     = " + roomState +
                ", Meal Plans        = " + mealPlans +
                '}';
    }
}
