package com.cxreports.api.base.services.http;

import com.cxreports.api.base.services.response.IResponseService;
import com.cxreports.api.base.services.response.ResponseService;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;

public class HttpService implements IHttpService {
    private final HttpClient httpClient;
    private final IResponseService responseService = new ResponseService();

    public HttpService(HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    @Override
    public <T> CompletableFuture<T> sendAsyncJSON(HttpRequest request, Class<T> classType) {
        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)).thenCompose(response -> {
            if (isSuccessfulResponse(response.statusCode())) {
                return CompletableFuture.completedFuture(response);
            } else {
                return responseService.handleErrorResponse(response);
            }
        }).thenApply(response ->
                responseService.deserializeJsonResponse(response, classType)
        );
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> sendAsyncDocument(HttpRequest request) {
        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofByteArray()).thenCompose(response -> {
            if (isSuccessfulResponse(response.statusCode())) {
                return CompletableFuture.completedFuture(response);
            } else {
                return responseService.handleErrorResponse(response);
            }
        }).thenApply(responseService::handleDocumentResponse);
    }

    private boolean isSuccessfulResponse(int statusCode) {
        return statusCode >= 200 && statusCode < 300;
    }
}
