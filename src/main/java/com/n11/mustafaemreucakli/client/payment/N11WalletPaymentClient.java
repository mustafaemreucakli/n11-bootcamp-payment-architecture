package com.n11.mustafaemreucakli.client.payment;

import com.n11.mustafaemreucakli.authentication.User;
import com.n11.mustafaemreucakli.client.payment.request.IPaymentRequest;
import com.n11.mustafaemreucakli.client.payment.request.N11WalletPaymentRequest;
import com.n11.mustafaemreucakli.client.payment.response.N11WalletPaymentResponse;

import java.util.UUID;
import java.util.logging.Logger;

public class N11WalletPaymentClient extends AbstractPaymentClient<N11WalletPaymentRequest, N11WalletPaymentResponse> {
    private static final Logger LOGGER = Logger.getLogger("GarantiPosPaymentClient");

    @Override
    public boolean supports(IPaymentRequest request) {
        return request instanceof N11WalletPaymentRequest;
    }

    @Override
    protected N11WalletPaymentResponse processPayment(User user, N11WalletPaymentRequest request) {
        LOGGER.info(String.format("Starting N11 Wallet payment. Amount: %s %s",
                request.getAmount(),
                request.getCurrency()
        ));


        //N11 Wallet services business logic implements

        return new N11WalletPaymentResponse(
                true,
                "n11-" + UUID.randomUUID()
        );
    }


}
