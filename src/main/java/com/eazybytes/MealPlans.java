package com.eazybytes;

public enum MealPlans {
    NONE(0),
    BREAKFAST(150),
    HALF_BOARD(300),
    FULL_BOARD(450);
private  final double mealPrice;

    MealPlans(double mealPrice) {
        this.mealPrice = mealPrice;
    }

    public double getMealPrice() {
        return mealPrice;
    }
}
