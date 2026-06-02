package com.cxreports.api.base.services.http;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public interface IHttpService {

    <T> CompletableFuture<T> sendAsyncJSON(HttpRequest request, Class<T> classType);

    CompletableFuture<HttpResponse<byte[]>> sendAsyncDocument(HttpRequest request);
}
