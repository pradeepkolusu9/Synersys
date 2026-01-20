package model;

import java.time.LocalDate;

public class Coupon {

    private LocalDate dateOfRedemption;
    private String travelClass;
    private boolean standby;
    private String mealCode;
    public Coupon(LocalDate dateOfRedemption, String travelClass,
                  boolean standby, String mealCode) {
        this.dateOfRedemption = dateOfRedemption;
        this.travelClass = travelClass;
        this.standby = standby;
        this.mealCode = mealCode;
    }
    public LocalDate getDateOfRedemption() {
        return dateOfRedemption;
    }
    public String getTravelClass() {
        return travelClass;
    }
    public boolean isStandby() {
        return standby;
    }

    public String getMealCode() {
        return mealCode;
    }
    public String toString() {
        return travelClass + " | Meal: " + mealCode;
    }
}
