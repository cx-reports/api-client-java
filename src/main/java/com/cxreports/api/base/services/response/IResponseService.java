package com.cxreports.api.base.services.response;

import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public interface IResponseService {
    <T> CompletableFuture<HttpResponse<T>> handleErrorResponse(HttpResponse<T> response);

    HttpResponse<byte[]> handleDocumentResponse(HttpResponse<byte[]> response);

    <T> T deserializeJsonResponse(HttpResponse<String> response, Class<T> classType);
}
