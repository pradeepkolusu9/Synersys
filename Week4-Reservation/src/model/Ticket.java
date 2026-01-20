package model;

import java.util.ArrayList;
import java.util.List;

public class Ticket implements Comparable<Ticket> {
    private String ticketingCode;
    private int number;
    private List<Coupon> coupons;
    public Ticket(String ticketingCode, int number) {
        this.ticketingCode = ticketingCode;
        this.number = number;
        this.coupons = new ArrayList<>();
    }
    public void addCoupon(Coupon coupon) {
        if (coupons.size() < 4) {
            coupons.add(coupon);
        }
    }
    public List<Coupon> getCoupons() {
        return coupons;
    }
    public int getNumber() {
        return number;
    }
    @Override
    public int compareTo(Ticket t) {
        return Integer.compare(this.number, t.number);
    }

    @Override
    public String toString() {
        return ticketingCode + " - " + number;
    }
}
