package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Customer {

    private String name;
    private LocalDate dateOfBirth;
    private List<Ticket> tickets;

    // Constructor
    public Customer(String name, LocalDate dateOfBirth) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.tickets = new ArrayList<>();
    }
    public void bookTicket(Ticket ticket) {
        tickets.add(ticket);
    }
    public void displayName() {
        System.out.println("Customer Name: " + name);
    }
    public void displayNumber() {
        for (Ticket t : tickets) {
            System.out.println("Ticket Number: " + t.getNumber());
        }
    }
    public void displayClass() {
        for (Ticket t : tickets) {
            for (Coupon c : t.getCoupons()) {
                System.out.println("Class: " + c.getTravelClass());
            }
        }
    }
    public void displayMealCode() {
        for (Ticket t : tickets) {
            for (Coupon c : t.getCoupons()) {
                System.out.println("Meal Code: " + c.getMealCode());
            }
        }
    }
}
