package com.eazybytes;

public class Invoice {
    private  String guestName;
    private final int roomNumber;
    private String roomCategory;
    private int nights;
    private double roomChargesPerNight ;
    private double mealChargesPerNight;
    private  double amountPaid;
    private String paymentMethod;
    private PaymentStatus paymentStatus;

    public Invoice(Room room, int nights) {
        this.guestName = room.getGuestName();
        this.roomNumber = room.getRoomNumber();
        this.roomCategory = room.getRoomCategory();
        this.nights = nights;
        this.mealChargesPerNight = room.getMealPlans().getMealPrice();
        this.roomChargesPerNight = room.calculateNightlyRate()-this.mealChargesPerNight;
        this.amountPaid = 0;
        this.paymentMethod = "";
        this.paymentStatus = PaymentStatus.UNPAID;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomCategory() {
        return roomCategory;
    }

    public void setRoomCategory(String roomCategory) {
        this.roomCategory = roomCategory;
    }

    public int getNights() {
        return nights;
    }

    public void setNights(int nights) {
        this.nights = nights;
    }

    public double getRoomChargesPerNight() {
        return roomChargesPerNight;
    }

    public void setRoomChargesPerNight(double roomChargesPerNight) {
        this.roomChargesPerNight = roomChargesPerNight;
    }

    public double getMealChargesPerNight() {
        return mealChargesPerNight;
    }

    public void setMealChargesPerNight(double mealChargesPerNight) {
        this.mealChargesPerNight = mealChargesPerNight;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }


}
