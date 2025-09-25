package com.company.adaptee;

public class KaspiPayment {
    public void makePayment(String phoneNumber, double amount) {
        System.out.println("Made a payment from Kaspi amount of " + amount + "tg from number " + phoneNumber);
    }
}
