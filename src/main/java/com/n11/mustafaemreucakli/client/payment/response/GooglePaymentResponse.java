package com.n11.mustafaemreucakli.client.payment.response;


public class GooglePaymentResponse implements IPaymentResponse {

    private final boolean successful;
    private final String transactionId;
    private final String googleAccountPayId;


    public GooglePaymentResponse(boolean successful, String transactionId, String googleAccountPayId) {
        this.successful = successful;
        this.transactionId = transactionId;
        this.googleAccountPayId = googleAccountPayId;
    }

    @Override
    public boolean isPaymentSuccessful() {
        return successful;
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }

    public String getGoogleAccountPayId() {
        return googleAccountPayId;
    }

}
