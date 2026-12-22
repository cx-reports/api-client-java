package com.cxreports.api.base.services.response;

import com.cxreports.api.exceptions.ApiException;
import com.cxreports.api.exceptions.ObjectDeserializationException;
import com.cxreports.api.util.ObjectMapperUtility;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;

public class ResponseService implements IResponseService {
    private final ObjectMapperUtility objectMapper = ObjectMapperUtility.getInstance();

    @Override
    public <T> CompletableFuture<HttpResponse<T>> handleErrorResponse(HttpResponse<T> response) {
        Object body = response.body();
        if (body instanceof byte[]) {
            body = new String((byte[]) body, StandardCharsets.UTF_8);
        }
        String errorMessage = String.format("HTTP %d: %s", response.statusCode(), body);

        // TODO: Create specific exceptions based on status codes
        ApiException exception = new ApiException(response.statusCode(), errorMessage);

        return CompletableFuture.failedFuture(exception);
    }

    @Override
    public HttpResponse<byte[]> handleDocumentResponse(HttpResponse<byte[]> response) {
        var responseBody = response.body();
        if (responseBody == null || responseBody.length == 0) {
            throw new ObjectDeserializationException("Empty response body received");
        }
        if (response.headers().allValues("content-type").stream().anyMatch(ct -> ct.contains("application/json"))) {
            throw new ApiException("Error while fetching document: " + new String(responseBody, StandardCharsets.UTF_8));
        }
        return response;
    }

    @Override
    public <T> T deserializeJsonResponse(HttpResponse<String> response, Class<T> classType) {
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
}
