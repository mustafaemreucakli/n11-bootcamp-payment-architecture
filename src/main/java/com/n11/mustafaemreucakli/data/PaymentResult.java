package com.n11.mustafaemreucakli.data;

public record PaymentResult(
        boolean status,
        String transactionId,
        String message
) {

    public static PaymentResult error(String message){
        return new PaymentResult(false, null, message);
    }

    public static PaymentResult success(String transactionId){
        return new PaymentResult(true, transactionId, "Payment Successfully");
    }

}
