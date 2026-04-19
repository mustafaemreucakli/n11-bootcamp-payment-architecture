package com.n11.mustafaemreucakli.client.payment.response;

public class N11WalletPaymentResponse implements IPaymentResponse{
    private final boolean successful;
    private final String transactionId;

    public N11WalletPaymentResponse(boolean successful, String transactionId) {
        this.successful = successful;
        this.transactionId = transactionId;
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
