package com.company;

import com.company.adaptee.HalyqPayment;
import com.company.adaptee.KaspiPayment;
import com.company.adapter.HalyqAdapter;
import com.company.adapter.KaspiAdapter;
import com.company.target.IPaymentExecutor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        IPaymentExecutor paymentProvider = null;

        String paymentType = "halyq";

        if(paymentType.toLowerCase().equals("halyq")){
            paymentProvider = new HalyqAdapter(new HalyqPayment());
        }

        else if(paymentType.toLowerCase().equals("kaspi")){
            paymentProvider = new KaspiAdapter(new KaspiPayment());
        }
        else {
            System.out.println("Invalid payment type: " + paymentType);
        }

        paymentProvider.processingPayment(100_000);
    }
}