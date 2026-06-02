package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class NonceToken {
    private final String nonce;

    @JsonCreator
    public NonceToken(@JsonProperty("nonce") String nonce) {
        if (nonce == null || nonce.trim().isEmpty()) {
            throw new IllegalArgumentException("Nonce cannot be null or empty");
        }
        this.nonce = nonce;    }

    @JsonProperty("nonce")
    public String getNonce() {
        return nonce;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NonceToken that = (NonceToken) o;
        return Objects.equals(nonce, that.nonce);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nonce);
    }

    @Override
    public String toString() {
        return "NonceToken{nonce='" + nonce + "'}";
    }
}
