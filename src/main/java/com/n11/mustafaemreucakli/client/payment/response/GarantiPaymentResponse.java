package com.n11.mustafaemreucakli.client.payment.response;


public class GarantiPaymentResponse implements IPaymentResponse {

    private final boolean successful;
    private final String transactionId;
    private final String authCode;
    private final String errorCode;
    private final String errorMessage;

    public GarantiPaymentResponse(boolean successful, String transactionId, String authCode, String errorCode,
                                  String errorMessage) {
        this.successful = successful;
        this.transactionId = transactionId;
        this.authCode = authCode;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    @Override
    public boolean isPaymentSuccessful() {
        return successful;
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }


    public String getAuthCode() {
        return authCode;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

}
