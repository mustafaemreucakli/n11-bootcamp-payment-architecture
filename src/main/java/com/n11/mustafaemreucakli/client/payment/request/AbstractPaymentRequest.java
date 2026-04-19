package com.n11.mustafaemreucakli.client.payment.request;

import java.math.BigDecimal;

public abstract class AbstractPaymentRequest implements IPaymentRequest {
    private final BigDecimal amount;
    private final CurrencyType currency;

    public AbstractPaymentRequest(BigDecimal amount, CurrencyType currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public CurrencyType getCurrency() {
        return currency;
    }

}
