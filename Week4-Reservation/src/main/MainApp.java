package main;

import model.*;
import java.time.LocalDate;

public class MainApp {

    public static void main(String[] args) {

        Customer customer =
                new Customer("Pradeep", LocalDate.of(2000, 5, 10));

        Ticket ticket =
                new Ticket("AI2026", 101);

        Coupon c1 =
                new Coupon(LocalDate.now(), "Economy", false, "VEG");

        Coupon c2 =
                new Coupon(LocalDate.now(), "Business", false, "NON-VEG");
        System.out.println("----------Customer Details------------");
        ticket.addCoupon(c1);
        ticket.addCoupon(c2);
        customer.bookTicket(ticket);
        customer.displayName();
        customer.displayNumber();
        customer.displayClass();
        customer.displayMealCode();
        System.out.println("--------------------------------------");
    }
}
