package com.n11.mustafaemreucakli.client.payment;

import com.n11.mustafaemreucakli.authentication.User;
import com.n11.mustafaemreucakli.client.payment.request.GarantiPaymentRequest;
import com.n11.mustafaemreucakli.client.payment.request.IPaymentRequest;
import com.n11.mustafaemreucakli.client.payment.response.GarantiPaymentResponse;

import java.util.UUID;
import java.util.logging.Logger;


public class GarantiPosPaymentClient extends AbstractPaymentClient<GarantiPaymentRequest, GarantiPaymentResponse> {

    private static final Logger LOGGER = Logger.getLogger("GarantiPosPaymentClient");

    private final String garantiAuthToken;

    public GarantiPosPaymentClient(String garantiAuthToken) {
        this.garantiAuthToken = garantiAuthToken;
    }

    @Override
    public boolean supports(IPaymentRequest request) {
        return request instanceof GarantiPaymentRequest;
    }

    @Override
    protected GarantiPaymentResponse processPayment(User user, GarantiPaymentRequest request) {
        LOGGER.info(String.format("Starting Garanti(token=%s) POS payment. Card Holder: %s, Amount: %s %s",
                garantiAuthToken,
                request.getCardHolderName(),
                request.getAmount(),
                request.getCurrency()));

        //Garanti services business logic implements

        return new GarantiPaymentResponse(
                true,
                "GARANTI-" + UUID.randomUUID(),
                "AUTH-987654",
                null,
                null
        );
    }

}
