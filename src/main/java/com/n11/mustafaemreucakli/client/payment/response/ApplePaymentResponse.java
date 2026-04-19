package com.n11.mustafaemreucakli.client.payment.response;

public class ApplePaymentResponse implements IPaymentResponse {

    private final boolean successful;
    private final String transactionId;
    private final String receiptData;

    public ApplePaymentResponse(boolean successful, String transactionId, String receiptData) {
        this.successful = successful;
        this.transactionId = transactionId;
        this.receiptData = receiptData;
    }

    @Override
    public boolean isPaymentSuccessful() {
        return successful;
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }

}
