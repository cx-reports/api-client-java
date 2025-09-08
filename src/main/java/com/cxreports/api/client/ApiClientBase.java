package com.cxreports.api.client;

import com.cxreports.api.exceptions.ApiException;
import com.cxreports.api.exceptions.ObjectDeserializationException;
import com.cxreports.api.util.ObjectMapperUtility;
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

    public <T> CompletableFuture<T> sendGetAsyncJSON(URI uri, Class<T> classType) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .GET()
                    .timeout(Duration.ofSeconds(30))
                    .build();

            return sendAsyncJSON(request, classType);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    public CompletableFuture<HttpResponse<byte[]>> sendGetAsyncDocument(URI uri) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .GET()
                    .timeout(Duration.ofSeconds(30))
                    .build();

            return sendAsyncDocument(request);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    public <T> CompletableFuture<T[]> sendGetArrayAsyncJSON(URI uri, Class<T> classType) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Authorization", "Bearer " + authToken)
                    .GET()
                    .timeout(Duration.ofSeconds(30))
                    .build();

            @SuppressWarnings("unchecked")
            Class<T[]> arrayClass = (Class<T[]>) Array.newInstance(classType, 0).getClass();
            return sendAsyncJSON(request, arrayClass);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }


    public <T> CompletableFuture<T> sendPostAsyncJSON(URI uri,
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

            return sendAsyncJSON(request, classType);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    public CompletableFuture<HttpResponse<byte[]>> sendPostAsyncDocument(URI uri,
                                                                         Object bodyObject) {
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
                    .timeout(Duration.ofSeconds(30))
                    .build();

            return sendAsyncDocument(request);
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }


    protected <T> CompletableFuture<T> sendAsyncJSON(HttpRequest request, Class<T> classType) {
        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)).thenCompose(response -> {
            if (isSuccessfulResponse(response.statusCode())) {
                return CompletableFuture.completedFuture(response);
            } else {
                return handleErrorResponse(response);
            }
        }).thenApply(response ->
                deserializeJsonResponse(response, classType)
        );
    }

    protected CompletableFuture<HttpResponse<byte[]>> sendAsyncDocument(HttpRequest request) {
        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofByteArray()).thenCompose(response -> {
            if (isSuccessfulResponse(response.statusCode())) {
                return CompletableFuture.completedFuture(response);
            } else {
                return handleErrorResponse(response);
            }
        }).thenApply(this::handleDocumentResponse);
    }

    private boolean isSuccessfulResponse(int statusCode) {
        return statusCode >= 200 && statusCode < 300;
    }


    private <T> T deserializeJsonResponse(HttpResponse<String> response, Class<T> classType) {
        try {
            String responseBody = response.body();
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

    private HttpResponse<byte[]> handleDocumentResponse(HttpResponse<byte[]> response) {
        var responseBody = response.body();
        if (responseBody == null || responseBody.length == 0) {
            throw new ObjectDeserializationException("Empty response body received");
        }
        if (response.headers().allValues("content-type").contains("application/json")) {
            throw new ApiException("Error while fetching document: ", responseBody.toString());
        }
        return response;
    }

    //    TODO: Read error response and create appropriate message
    private <T> CompletableFuture<HttpResponse<T>> handleErrorResponse(HttpResponse<T> response) {
        String errorMessage = String.format("HTTP %d: %s", response.statusCode(), response.body());

        // TODO: Create specific exceptions based on status codes
        ApiException exception = new ApiException(errorMessage);

        return CompletableFuture.failedFuture(exception);
    }
}
