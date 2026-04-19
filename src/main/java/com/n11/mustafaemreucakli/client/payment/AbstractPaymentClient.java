package com.n11.mustafaemreucakli.client.payment;

import com.n11.mustafaemreucakli.authentication.User;
import com.n11.mustafaemreucakli.client.payment.request.IPaymentRequest;
import com.n11.mustafaemreucakli.client.payment.response.IPaymentResponse;
import com.n11.mustafaemreucakli.exception.UnsupportablePaymentRequestException;

public abstract class AbstractPaymentClient<T extends IPaymentRequest, R extends IPaymentResponse> implements IPaymentClient {

    @Override
    @SuppressWarnings("unchecked")
    public IPaymentResponse makePayment(User user, IPaymentRequest request) {
        if (!supports(request)) {
            throw new UnsupportablePaymentRequestException(request.getClass().getSimpleName());
        }
        return processPayment(user, (T) request);
    }

    protected abstract R processPayment(User user, T request);

}
