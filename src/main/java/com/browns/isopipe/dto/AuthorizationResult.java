package com.browns.isopipe.dto;

public class AuthorizationResult {

    private String card;
    private long latencyMs;

    public AuthorizationResult(String card, long latencyMs) {
        this.card = card;
        this.latencyMs = latencyMs;
    }

    public String getCard() {
        return card;
    }

    public long getLatencyMs() {
        return latencyMs;
    }
}
