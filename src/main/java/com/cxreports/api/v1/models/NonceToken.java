package com.cxreports.api.v1.models;

public class NonceToken {
    private final String nonce;

    public NonceToken(String nonce) {
        if (nonce == null || nonce.trim().isEmpty()) {
            throw new IllegalArgumentException("Nonce cannot be null or empty");
        }
        this.nonce = nonce;    }

    public String getNonce() {
        return nonce;
    }
}
