package com.payment.creditcard.impl;

import com.payment.creditcard.card.CreditCard;

public class CreditCardImpl implements CreditCard {
    @Override
    public void insert(){
        System.out.println("Payment through Credit Card");
    }

    @Override
    public void swipe(){
        System.out.println("Swipe ");
    }
}
