package com.cxreports.api.v1.services.nonce;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.NonceToken;
import com.cxreports.api.v1.services.util.uri.IUriService;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public class NonceService implements INonceService {
    private final IApiService apiService;
    private final IUriService uriService;

    public NonceService(IApiService apiService, IUriService uriService) {
        this.uriService = uriService;
        this.apiService = apiService;
    }

    @Override
    public CompletableFuture<NonceToken> createNonceAuthToken() throws URISyntaxException {
        return apiService.sendPostAsyncJSON(uriService.resolveNoncePath(), null, NonceToken.class);
    }
}
