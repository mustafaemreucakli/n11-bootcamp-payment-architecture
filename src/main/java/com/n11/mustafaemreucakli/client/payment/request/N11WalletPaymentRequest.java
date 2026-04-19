package com.n11.mustafaemreucakli.client.payment.request;

import java.math.BigDecimal;

public class N11WalletPaymentRequest extends AbstractPaymentRequest{
    public N11WalletPaymentRequest(BigDecimal amount, CurrencyType currency) {
        super(amount, currency);
    }
}
