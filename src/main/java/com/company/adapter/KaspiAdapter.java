package com.company.adapter;

import com.company.adaptee.KaspiPayment;
import com.company.target.IPaymentProcessor;

public class KaspiAdapter implements IPaymentProcessor {
    private final KaspiPayment kaspiPayment;

    public KaspiAdapter(KaspiPayment kaspiPayment) {
        this.kaspiPayment = kaspiPayment;
    }

    @Override
    public void processingPayment(double amount) {
        String paymentMethod = "8(708) 897 00 11";
        this.kaspiPayment.makePayment(paymentMethod, amount);
    }
}
