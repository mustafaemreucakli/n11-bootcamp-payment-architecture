package com.n11.mustafaemreucakli.client.payment;

import com.n11.mustafaemreucakli.authentication.User;
import com.n11.mustafaemreucakli.client.payment.request.ApplePaymentRequest;
import com.n11.mustafaemreucakli.client.payment.request.IPaymentRequest;
import com.n11.mustafaemreucakli.client.payment.response.ApplePaymentResponse;

import java.util.UUID;
import java.util.logging.Logger;

public class ApplePaymentClient extends AbstractPaymentClient<ApplePaymentRequest, ApplePaymentResponse> {

    private static final Logger LOGGER = Logger.getLogger("ApplePaymentClient");

    private final String appleClientUsername;
    private final String appleClientPassword;

    public ApplePaymentClient(String appleClientUsername, String appleClientPassword){
        this.appleClientPassword = appleClientPassword;
        this.appleClientUsername = appleClientUsername;
    }

    @Override
    public boolean supports(IPaymentRequest request) {
        return request instanceof ApplePaymentRequest;
    }

    @Override
    protected ApplePaymentResponse processPayment(User user, ApplePaymentRequest request) {
        LOGGER.info(String.format("Starting Apple(username=%s, password=%s) Pay payment. Amount: %s %s",
                appleClientUsername,
                appleClientPassword,
                request.getAmount(),
                request.getCurrency()));

        //Apple services business logic implements

        return new ApplePaymentResponse(
                true,
                "APPLE-" + UUID.randomUUID(),
                "RECEIPT_DATA_XYZ_12345"
        );
    }

}

