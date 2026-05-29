package com.payment.creditcard.runner;

import com.payment.creditcard.card.CreditCard;
import com.payment.creditcard.impl.CreditCardImpl;
import com.payment.creditcard.upi.Upi;

public class PaymentRunner {
    public static void main(String[] args) {
        CreditCard payment = new CreditCardImpl();
        CreditCard payment1 = new Upi();

        payment.insert();
        payment1.swipe();
    }
}