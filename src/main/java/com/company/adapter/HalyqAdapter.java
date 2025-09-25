package com.company.adapter;

import com.company.adaptee.HalyqPayment;
import com.company.target.IPaymentExecutor;

public class HalyqAdapter implements IPaymentExecutor {
    private final HalyqPayment halyqPayment;

    public HalyqAdapter(HalyqPayment halyqPayment) {
        this.halyqPayment = halyqPayment;
    }

    @Override
    public void processingPayment(double amount) {
        String cardNumber = "9876 1234 5678 1298";
        halyqPayment.charge(cardNumber, amount);
    }
}
