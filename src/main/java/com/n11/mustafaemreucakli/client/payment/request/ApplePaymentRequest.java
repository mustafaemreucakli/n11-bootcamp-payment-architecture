package com.n11.mustafaemreucakli.client.payment.request;

import java.math.BigDecimal;

public class ApplePaymentRequest extends AbstractPaymentRequest {
    
    private final String applePayToken;

    public ApplePaymentRequest(BigDecimal amount, CurrencyType currency, String applePayToken) {
        super(amount, currency);
        this.applePayToken = applePayToken;
    }

    public String getApplePayToken() {
        return applePayToken;
    }

}
