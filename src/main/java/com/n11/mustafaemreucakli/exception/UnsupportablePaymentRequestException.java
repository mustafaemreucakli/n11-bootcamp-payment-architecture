package com.n11.mustafaemreucakli.exception;

public class UnsupportablePaymentRequestException extends IllegalArgumentException {

    public UnsupportablePaymentRequestException(String requestType) {
        super(String.format("The provided payment request type '%s' is not supported by this client.", requestType));
    }

}
