package com.n11.mustafaemreucakli;


import com.n11.mustafaemreucakli.authentication.User;
import com.n11.mustafaemreucakli.client.payment.*;
import com.n11.mustafaemreucakli.client.payment.request.*;
import com.n11.mustafaemreucakli.service.PaymentManagerService;
import com.n11.mustafaemreucakli.data.PaymentResult;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Logger;

public class Main {

    private static Logger LOGGER = Logger.getLogger("Payment Main");

    private static final Set<IPaymentClient> SUPPORTED_CLIENTS = Set.of(
            new GarantiPosPaymentClient("n11-garanti-token"),
            new ApplePaymentClient("n11", "Abc123456**"),
            new GooglePaymentClient(),
            new N11WalletPaymentClient()
    );

    public static void main(String[] args) {
        PaymentManagerService paymentManagerService = new PaymentManagerService(SUPPORTED_CLIENTS);

        User authenticatedUser = buildMockAuthenticatedUser();

        BigDecimal amount = BigDecimal.valueOf(1999.99);
        CurrencyType currency = CurrencyType.TRY;

        LOGGER.info("Make Garanti Credit Card Payment");

        GarantiPaymentRequest garantiPaymentRequest = new GarantiPaymentRequest(
                amount,
                currency,
                "Mustafa Emre Uçaklı",
                "5105105105105100",
                "06",
                "2036",
                "346"
        );

        PaymentResult garantiPaymentResult = paymentManagerService.makePayment(authenticatedUser, garantiPaymentRequest);

        LOGGER.info("Garanti Credit Card Payment Successfully, Transaction ID: " + garantiPaymentResult.transactionId());

        LOGGER.info("Make Apple Pay Payment");

        ApplePaymentRequest applePaymentRequest = new ApplePaymentRequest(
                amount,
                currency,
                "apple_pay_mock_token_123456789"
        );

        PaymentResult applePaymentResult = paymentManagerService.makePayment(authenticatedUser, applePaymentRequest);

        LOGGER.info("Apple Pay Payment Successfully, Transaction ID: " + applePaymentResult.transactionId());

        LOGGER.info("Make Google Pay Payment");

        GooglePaymentRequest googlePaymentRequest = new GooglePaymentRequest(
                amount,
                currency,
                "test@gmail.com",
                "google_mustafa_token"
        );

        PaymentResult googlePaymentResult = paymentManagerService.makePayment(authenticatedUser, googlePaymentRequest);

        LOGGER.info("Google Pay Payment Successfully, Transaction ID: " + googlePaymentResult.transactionId());

        LOGGER.info("Make N11 Wallet Payment");

        N11WalletPaymentRequest n11WalletPaymentRequest = new N11WalletPaymentRequest(
                amount,
                currency
        );

        PaymentResult n11WalletPaymentResult = paymentManagerService.makePayment(authenticatedUser, n11WalletPaymentRequest);

        LOGGER.info("N11 Wallet Payment Successfully, Transaction Id: " + n11WalletPaymentResult.transactionId());

    }

    private static User buildMockAuthenticatedUser() {
        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setEmail("test@gmail.com");
        user.setPhone("+901234567890");
        user.setFirstName("Test First Name");
        user.setLastName("Test Last Name");
        return user;
    }
}