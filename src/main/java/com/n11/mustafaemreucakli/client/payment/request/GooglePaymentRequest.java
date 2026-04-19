package com.n11.mustafaemreucakli.client.payment.request;

import java.math.BigDecimal;

public class GooglePaymentRequest extends AbstractPaymentRequest {
    private final String gmailAccount;
    private final String googleToken;

    public GooglePaymentRequest(BigDecimal amount,
                                CurrencyType currency,
                                String gmailAccount,
                                String googleToken
    ) {
        super(amount, currency);
        this.gmailAccount = gmailAccount;
        this.googleToken = googleToken;
    }

    public String getGmailAccount(){
        return gmailAccount;
    }

    public String getGoogleToken(){
        return googleToken;
    }
}
