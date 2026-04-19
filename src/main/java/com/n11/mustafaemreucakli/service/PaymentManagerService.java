package com.n11.mustafaemreucakli.service;

import com.n11.mustafaemreucakli.authentication.User;
import com.n11.mustafaemreucakli.client.payment.IPaymentClient;
import com.n11.mustafaemreucakli.client.payment.request.IPaymentRequest;
import com.n11.mustafaemreucakli.client.payment.response.IPaymentResponse;
import com.n11.mustafaemreucakli.data.PaymentResult;
import com.n11.mustafaemreucakli.exception.PaymentClientNotFoundException;

import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PaymentManagerService {

    private static final Logger LOGGER = Logger.getLogger("PaymentManagerService");

    private final Set<IPaymentClient> paymentClients;

    public PaymentManagerService(Set<IPaymentClient> paymentClients) {
        this.paymentClients = paymentClients;
    }

    public PaymentResult makePayment(User user, IPaymentRequest request) {
        LOGGER.info(String.format("User(%s,%s) payment started", user.getEmail(), user.getId()));
        try {
            IPaymentClient client = getPaymentClient(request);
            IPaymentResponse response = client.makePayment(user, request);

            LOGGER.info(String.format("User(%s,%s) payment ended", user.getEmail(), user.getId()));

            return PaymentResult.success(response.getTransactionId());
        } catch (Exception exception) {
            LOGGER.log(Level.SEVERE, "Payment processing error for user: " + user.getId(), exception);
            return PaymentResult.error(exception.getMessage());
        }
    }

    private IPaymentClient getPaymentClient(IPaymentRequest request) {
        return paymentClients.stream()
                .filter(client -> client.supports(request))
                .findFirst()
                .orElseThrow(PaymentClientNotFoundException::new);
    }

}
