package com.cxreports.api.base.services.api;

import com.cxreports.api.base.services.http.HttpService;
import com.cxreports.api.base.services.http.IHttpService;
import com.cxreports.api.util.ObjectMapperUtility;

import java.lang.reflect.Array;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

public class ApiService implements IApiService {
    private final String authToken;
    private final Duration requestTimeout;
    private final IHttpService httpService;
    private final ObjectMapperUtility objectMapper = ObjectMapperUtility.getInstance();

    public ApiService(String authToken, HttpClient httpClient, Duration requestTimeout) {
        this.httpService = new HttpService(httpClient);
        this.authToken = authToken;
        this.requestTimeout = requestTimeout;
    }

    @Override
    public <T> CompletableFuture<T> sendGetAsyncJSON(URI uri, Class<T> classType) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .GET()
                    .timeout(requestTimeout)
                    .build();

            return httpService.sendAsyncJSON(request, classType);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> sendGetAsyncDocument(URI uri) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .GET()
                    .timeout(requestTimeout)
                    .build();

            return httpService.sendAsyncDocument(request);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    @Override
    public <T> CompletableFuture<T[]> sendGetArrayAsyncJSON(URI uri, Class<T> classType) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .GET()
                    .timeout(requestTimeout)
                    .build();

            @SuppressWarnings("unchecked")
            Class<T[]> arrayClass = (Class<T[]>) Array.newInstance(classType, 0).getClass();
            return httpService.sendAsyncJSON(request, arrayClass);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    @Override
    public <T> CompletableFuture<T> sendPostAsyncJSON(URI uri, Object bodyObject, Class<T> classType) {
        try {
            String jsonBody = objectMapper.serialize(bodyObject);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody, StandardCharsets.UTF_8))
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .timeout(requestTimeout)
                    .build();

            return httpService.sendAsyncJSON(request, classType);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> sendPostAsyncDocument(URI uri, Object bodyObject) {
        try {
            String jsonBody = objectMapper.serialize(bodyObject);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody, StandardCharsets.UTF_8))
                    .header("Content-Type", "application/json")
                    .header("Accept", String.join(", ",
                            "application/pdf",
                            "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                            "application/json"
                    ))
                    .timeout(requestTimeout)
                    .build();

            return httpService.sendAsyncDocument(request);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }
}
