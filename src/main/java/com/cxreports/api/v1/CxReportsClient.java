package com.cxreports.api.v1;

import com.cxreports.api.client.ApiClientBase;
import com.cxreports.api.exceptions.ApiException;
import com.cxreports.api.exceptions.MissingWorkspaceException;
import com.cxreports.api.util.ObjectMapperUtility;
import com.cxreports.api.util.UriBuilder;
import com.cxreports.api.v1.models.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class CxReportsClient extends ApiClientBase implements IClient {
    private final ObjectMapperUtility objectMapper = ObjectMapperUtility.getInstance();
    private final String baseUrl;
    private final String authToken;
    private final Integer defaultWorkspaceId;
    private final String defaultWorkspaceCode;
    private final String defaultTimezone;

    public CxReportsClient(String baseUrl, String authToken, int defaultWorkspaceId, String defaultWorkspaceCode, String defaultTimezone, HttpClient httpClient) {
        super(httpClient, authToken);
        this.baseUrl = baseUrl;
        this.authToken = authToken;
        this.defaultWorkspaceId = defaultWorkspaceId;
        this.defaultWorkspaceCode = defaultWorkspaceCode;
        this.defaultTimezone = defaultTimezone;
    }

    @Override
    public CompletableFuture<NonceToken> createNonceAuthToken() throws URISyntaxException {
        return sendPostAsyncJSON(resolveEndpointUrl("nonce-tokens", null), null, NonceToken.class);
    }

    @Override
    public CompletableFuture<HttpResponse> downloadPdfAsync(ReportParams params) throws JsonProcessingException, URISyntaxException {
        String workspaceId = getWorkspaceId(params.getWorkspace());
        String reportId = getReportId(params.getReport());
        var query = objectMapper.encodeQueryParams(params.getQueryParams(), defaultTimezone);
        String path = String.format("ws/%s/reports/%s/pdf", URLEncoder.encode(workspaceId, StandardCharsets.UTF_8), URLEncoder.encode(reportId, StandardCharsets.UTF_8));
        var uri = resolveEndpointUrl(path, query);
        return sendGetAsyncJSON(uri, HttpResponse.class);
    }

    @Override
    public CompletableFuture<TemporaryDataResponse> pushTemporaryData(JsonNode content, OffsetDateTime expires, WorkspaceKey workspaceKey) throws URISyntaxException {
        String workspaceId = getWorkspaceId(workspaceKey);
        TemporaryDataCreate data = new TemporaryDataCreate(content, expires);
        String path = String.format("ws/%s/temporary-data", URLEncoder.encode(workspaceId, StandardCharsets.UTF_8));
        var uri = resolveEndpointUrl(path, null);
        return sendPostAsyncJSON(uri, data, TemporaryDataResponse.class);
    }

    @Override
    public CompletableFuture<Report[]> getReportsAsync(WorkspaceKey workspaceKey, String type, Integer limit, Integer offset) throws URISyntaxException {
        String workspaceId = getWorkspaceId(workspaceKey);
        String path = String.format("ws/%s/reports", URLEncoder.encode(workspaceId, StandardCharsets.UTF_8));
        var uri = resolveEndpointUrl(path, null);
        return sendGetArrayAsyncJSON(uri, Report.class);
    }

    @Override
    public CompletableFuture<Workspace[]> getWorkspacesAsync() throws URISyntaxException {
        var uri = resolveEndpointUrl("workspaces", null);
        System.out.println("URI: " + uri);
        return sendGetArrayAsyncJSON(uri, Workspace.class);
    }

    @Override
    public URI getReportPdfDownloadUrl(ReportParams params) throws JsonProcessingException, URISyntaxException {
        String workspaceId = getWorkspaceId(params.getWorkspace());
        String reportId = getReportId(params.getReport());
        var query = objectMapper.encodeQueryParams(params.getQueryParams(), defaultTimezone);
        String path = String.format("ws/%s/reports/%s/pdf", URLEncoder.encode(workspaceId, StandardCharsets.UTF_8), URLEncoder.encode(reportId, StandardCharsets.UTF_8));
        return resolveEndpointUrl(path, query);

    }

    @Override
    public CompletableFuture<String> getReportPreviewUrl(ReportParams params) throws JsonProcessingException, URISyntaxException {
        String workspaceId = getWorkspaceId(params.getWorkspace());
        String reportId = getReportId(params.getReport());
        var query = objectMapper.encodeQueryParams(params.getQueryParams(), defaultTimezone);
        String path = String.format("ws/%s/reports/%s/preview", URLEncoder.encode(workspaceId, StandardCharsets.UTF_8), URLEncoder.encode(reportId, StandardCharsets.UTF_8));
        var uri = resolveEndpointUrl(path, query);
        return sendGetAsyncJSON(uri, String.class);
    }

    protected URI resolveEndpointUrl(String endpointPath, Map<String, Object> query) throws URISyntaxException {
        return resolveEndpointWithApiPath("/api/v1/", endpointPath, query);
    }

    protected URI resolveEndpointWithApiPath(String apiPath, String endpointPath, Map<String, Object> query) throws URISyntaxException {
        return UriBuilder.getUri(baseUrl, apiPath, endpointPath, query);
    }

    protected String getWorkspaceId(WorkspaceKey workspace) {
        return Optional.ofNullable(workspace)
                .map(w -> Optional.ofNullable(w.getId())
                        .map(String::valueOf)
                        .orElse(w.getCode()))
                .orElseGet(this::getDefaultWorkspaceId);
    }

    protected String getReportId(ReportKey report) {
        String reportId = Optional.ofNullable(report)
                .map(r -> Optional.ofNullable(r.getId())
                        .map(String::valueOf)
                        .orElse(r.getTypeCode()))
                .orElseThrow(() -> new ApiException(
                        "Invalid report identification. Missing either reportId or reportType."
                ));
        return reportId;
    }

    protected String getDefaultWorkspaceId() {
        if (defaultWorkspaceId != null)
            return defaultWorkspaceId.toString();
        else if (!defaultWorkspaceCode.isBlank()) {
            return defaultWorkspaceCode;
        } else throw new MissingWorkspaceException();
    }
}
