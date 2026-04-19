package com.n11.mustafaemreucakli.client.payment;

import com.n11.mustafaemreucakli.authentication.User;
import com.n11.mustafaemreucakli.client.payment.request.IPaymentRequest;
import com.n11.mustafaemreucakli.client.payment.response.IPaymentResponse;

public interface IPaymentClient {
    boolean supports(IPaymentRequest request);
    IPaymentResponse makePayment(User user, IPaymentRequest request);
}
