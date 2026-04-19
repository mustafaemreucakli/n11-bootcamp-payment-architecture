package com.n11.mustafaemreucakli.client.payment.request;

import java.math.BigDecimal;

public class GarantiPaymentRequest extends AbstractPaymentRequest {
    
    private final String cardHolderName;
    private final String cardNumber;
    private final String expirationMonth;
    private final String expirationYear;
    private final String cvv;

    public GarantiPaymentRequest(BigDecimal amount, CurrencyType currency, String cardHolderName, String cardNumber,
                                 String expirationMonth, String expirationYear, String cvv) {
        super(amount, currency);
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.expirationMonth = expirationMonth;
        this.expirationYear = expirationYear;
        this.cvv = cvv;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getExpirationMonth() {
        return expirationMonth;
    }

    public String getExpirationYear() {
        return expirationYear;
    }


    public String getCvv() {
        return cvv;
    }

}
