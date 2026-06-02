package com.cxreports.api.v1.services.nonce;

import com.cxreports.api.v1.models.NonceToken;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public interface INonceService {
    CompletableFuture<NonceToken> createNonceAuthToken() throws URISyntaxException;
}
