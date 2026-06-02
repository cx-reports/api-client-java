package com.cxreports.api.base.services.api;

import java.net.URI;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public interface IApiService {
    <T> CompletableFuture<T> sendGetAsyncJSON(URI uri, Class<T> classType);

    CompletableFuture<HttpResponse<byte[]>> sendGetAsyncDocument(URI uri);

    <T> CompletableFuture<T[]> sendGetArrayAsyncJSON(URI uri, Class<T> classType);

    <T> CompletableFuture<T> sendPostAsyncJSON(URI uri,
                                               Object bodyObject, Class<T> classType);

    CompletableFuture<HttpResponse<byte[]>> sendPostAsyncDocument(URI uri,
                                                                  Object bodyObject);
}
