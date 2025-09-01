package com.cxreports.api.client;

import com.cxreports.api.exceptions.ApiException;
import com.cxreports.api.exceptions.ObjectDeserializationException;
import com.cxreports.api.util.ObjectMapperUtility;
import com.cxreports.api.util.UriBuilder;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;

import java.lang.reflect.Array;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public abstract class ApiClientBase {
    protected static final PropertyNamingStrategy NAMING_STRATEGY = PropertyNamingStrategies.UPPER_CAMEL_CASE;
    private final ObjectMapperUtility objectMapper = ObjectMapperUtility.getInstance();
    private final HttpClient httpClient;
    private final String authToken;

    public ApiClientBase(HttpClient httpClient, String authToken) {
        this.httpClient = httpClient;
        this.authToken = authToken;
    }

    public <T> CompletableFuture<T> sendGetAsync(URI uri, Class<T> classType) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .GET()
                    .timeout(Duration.ofSeconds(30))
                    .build();

            return sendAsync(request, classType);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }
    public <T> CompletableFuture<T[]> sendGetArrayAsync(URI uri, Class<T> classType) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .GET()
                    .timeout(Duration.ofSeconds(30))
                    .build();

            @SuppressWarnings("unchecked")
            Class<T[]> arrayClass = (Class<T[]>) Array.newInstance(classType, 0).getClass();

            return sendAsync(request, arrayClass);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }


    public <T> CompletableFuture<T> sendPostAsync(URI uri,
                                                  Object bodyObject, Class<T> classType) {
        try {
            String jsonBody = objectMapper.serialize(bodyObject);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody, StandardCharsets.UTF_8))
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .timeout(Duration.ofSeconds(30))
                    .build();

            return sendAsync(request, classType);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return CompletableFuture.failedFuture(e);
        }
    }


    protected <T> CompletableFuture<T> sendAsync(HttpRequest request, Class<T> classType) {
        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)).thenCompose(response -> {

            if (isSuccessfulResponse(response.statusCode())) {
                return CompletableFuture.completedFuture(response);
            } else {
                return handleErrorResponse(response);
            }
        }).thenApply(response -> deserializeResponse(response, classType));
    }

    private boolean isSuccessfulResponse(int statusCode) {
        return statusCode >= 200 && statusCode < 300;
    }

    private CompletableFuture<HttpResponse<String>> handleErrorResponse(HttpResponse<String> response) {
        String errorMessage = String.format("HTTP %d: %s", response.statusCode(), response.body());

        // TODO: Create specific exceptions based on status codes
        ApiException exception = new ApiException(errorMessage);

        return CompletableFuture.failedFuture(exception);
    }

    private <T> T deserializeResponse(HttpResponse<String> response, Class<T> classType) {
        try {
            String responseBody = response.body();

            // Handle empty responses
            if (responseBody == null || responseBody.trim().isEmpty()) {
                if (classType == Void.class || classType == void.class) {
                    return null;
                }
                throw new ObjectDeserializationException("Empty response body received");
            }

            return objectMapper.deserialize(responseBody, classType);
        } catch (JsonProcessingException e) {
            throw new ObjectDeserializationException(e.getMessage());
        }
    }
}
