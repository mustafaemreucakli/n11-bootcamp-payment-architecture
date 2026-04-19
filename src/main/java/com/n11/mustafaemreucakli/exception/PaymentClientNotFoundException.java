package com.n11.mustafaemreucakli.exception;

public class PaymentClientNotFoundException extends RuntimeException {

    public PaymentClientNotFoundException() {
        super("No suitable payment client found to support this transaction type.");
    }

}
