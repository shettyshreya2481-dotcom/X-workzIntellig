package com.payment.creditcard.upi;

import com.payment.creditcard.card.CreditCard;

public class Upi implements CreditCard {

    @Override
    public void swipe() {
        System.out.println("UPI PIN");
    }

    @Override
    public void insert() {
        System.out.println("Swipe Successfull");

    }
}
