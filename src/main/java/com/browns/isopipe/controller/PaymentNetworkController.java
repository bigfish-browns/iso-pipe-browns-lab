package com.browns.isopipe.controller;

import com.browns.isopipe.config.PaymentProperties;
import com.browns.isopipe.dto.AuthorizationResult;
import com.browns.isopipe.dto.PaymentNetworkResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PaymentNetworkController {

    private final PaymentProperties props;

    public PaymentNetworkController(PaymentProperties props) {
        this.props = props;
    }

    @GetMapping("/api/v1/payments/network/authorize")
    public PaymentNetworkResponse authorizePayment() throws InterruptedException {

        String psp = props.getPsp();
        int cardCount = props.getCards().getCount();

        List<AuthorizationResult> results = new ArrayList<>();

        for (int i = 1; i <= cardCount; i++) {
            long latency = 50 + (long) (Math.random() * 150);
            Thread.sleep(latency);
            results.add(new AuthorizationResult("card-" + i, latency));
        }

        return new PaymentNetworkResponse(psp, cardCount, results);
    }
}
