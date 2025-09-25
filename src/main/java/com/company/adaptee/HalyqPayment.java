package com.company.adaptee;

public class HalyqPayment {
    public void charge(String cardNumber, double amount) {
        System.out.println("Charging " + amount + "tg from Halyq with card: " + cardNumber);
    }
}
