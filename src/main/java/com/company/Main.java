package com.company;

import com.company.adaptee.HalyqPayment;
import com.company.adaptee.KaspiPayment;
import com.company.adapter.HalyqAdapter;
import com.company.adapter.KaspiAdapter;
import com.company.target.IPaymentProcessor;

public class Main {
    public static void main(String[] args) {
        IPaymentProcessor kaspiPaymentProcessor = new KaspiAdapter(new KaspiPayment());
        kaspiPaymentProcessor.processingPayment(1_000_000);
        System.out.println();

        IPaymentProcessor halyqPaymentProcessor = new HalyqAdapter(new HalyqPayment());
        halyqPaymentProcessor.processingPayment(100_000);

    }
}