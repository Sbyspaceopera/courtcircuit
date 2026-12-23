// Written by claude opus 5.5
package org.example.courtcircuit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.math.BigDecimal;
import java.util.List;

// The return to /payment/{id}/success comes from the browser, so anyone can type it.
// Before marking an order paid, we ask PayPal itself (PDT: Payment Data Transfer).
@Service
public class PayPalService {
    private final String url;
    private final String pdtToken;

    @Autowired
    public PayPalService(@Value("${paypal.url}") String url,
                         @Value("${paypal.pdt-token}") String pdtToken) {
        this.url = url;
        this.pdtToken = pdtToken;
    }

    // True only if PayPal confirms that this transaction paid this amount
    public boolean isPaid(String transactionId, BigDecimal amount) {
        if (transactionId == null) {
            return false;
        }

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("cmd", "_notify-synch");
        form.add("tx", transactionId);
        form.add("at", pdtToken);

        try {
            String answer = RestClient.create().post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(form)
                    .retrieve()
                    .body(String.class);

            return checkAnswer(answer, amount);
        } catch (RestClientException e) {
            // PayPal unreachable: the order stays pending
            return false;
        }
    }

    // PayPal answers "SUCCESS" then one "key=value" per line, or "FAIL"
    boolean checkAnswer(String answer, BigDecimal amount) {
        if (answer == null || !answer.startsWith("SUCCESS")) {
            return false;
        }

        List<String> lines = answer.lines().toList();

        return lines.contains("payment_status=Completed")
                // The amount in the form can be changed in the browser
                && lines.contains("mc_gross=" + amount)
                && lines.contains("mc_currency=EUR");
    }
}
