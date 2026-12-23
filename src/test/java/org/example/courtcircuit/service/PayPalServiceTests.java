// Written by claude opus 5.5
package org.example.courtcircuit.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Checks the answer of PayPal, without calling PayPal
class PayPalServiceTests {
    private static final BigDecimal TOTAL = new BigDecimal("7.20");

    private final PayPalService payPalService = new PayPalService("http://paypal.invalid", "token");

    @Test
    void completedPaymentIsAccepted() {
        String answer = "SUCCESS\npayment_status=Completed\nmc_gross=7.20\nmc_currency=EUR\n";

        assertTrue(payPalService.checkAnswer(answer, TOTAL));
    }

    @Test
    void unknownTransactionIsRefused() {
        assertFalse(payPalService.checkAnswer("FAIL\nError: 4002", TOTAL));
    }

    @Test
    void pendingPaymentIsRefused() {
        String answer = "SUCCESS\npayment_status=Pending\nmc_gross=7.20\nmc_currency=EUR\n";

        assertFalse(payPalService.checkAnswer(answer, TOTAL));
    }

    @Test
    void lowerAmountIsRefused() {
        // The amount was changed in the browser before going to PayPal
        String answer = "SUCCESS\npayment_status=Completed\nmc_gross=0.01\nmc_currency=EUR\n";

        assertFalse(payPalService.checkAnswer(answer, TOTAL));
    }
}
