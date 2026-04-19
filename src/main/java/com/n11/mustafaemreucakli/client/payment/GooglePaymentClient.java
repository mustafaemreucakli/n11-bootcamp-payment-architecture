package com.n11.mustafaemreucakli.client.payment;


import com.n11.mustafaemreucakli.authentication.User;
import com.n11.mustafaemreucakli.client.payment.request.GooglePaymentRequest;
import com.n11.mustafaemreucakli.client.payment.request.IPaymentRequest;
import com.n11.mustafaemreucakli.client.payment.response.GooglePaymentResponse;

import java.util.UUID;
import java.util.logging.Logger;


public class GooglePaymentClient extends AbstractPaymentClient<GooglePaymentRequest, GooglePaymentResponse> {

    private static final Logger LOGGER = Logger.getLogger("GooglePaymentClient");

    @Override
    public boolean supports(IPaymentRequest request) {
        return request instanceof GooglePaymentRequest;
    }

    @Override
    protected GooglePaymentResponse processPayment(User user, GooglePaymentRequest request) {
        LOGGER.info(String.format("Starting Google Pay(%s) payment. Amount: %s %s",
                request.getGoogleToken(),
                request.getAmount(),
                request.getCurrency()));

        //Google services business logic implements

        return new GooglePaymentResponse(
                true,
                "GOOGLE-" + UUID.randomUUID(),
                "GOOGLE-PAY-01");
    }

}

