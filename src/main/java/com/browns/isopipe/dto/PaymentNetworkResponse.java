package com.browns.isopipe.dto;

import java.util.List;

public class PaymentNetworkResponse {

    private String network;
    private int totalCards;
    private List<AuthorizationResult> authorizations;

    public PaymentNetworkResponse(String network, int totalCards, List<AuthorizationResult> authorizations) {
        this.network = network;
        this.totalCards = totalCards;
        this.authorizations = authorizations;
    }

    public String getNetwork() {
        return network;
    }

    public int getTotalCards() {
        return totalCards;
    }

    public List<AuthorizationResult> getAuthorizations() {
        return authorizations;
    }
}
