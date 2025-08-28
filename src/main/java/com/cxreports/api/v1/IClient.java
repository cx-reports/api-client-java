package com.cxreports.api.v1;

import com.cxreports.api.v1.models.*;
import com.fasterxml.jackson.databind.JsonNode;

import java.net.http.HttpResponse;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface IClient {
    CompletableFuture<NonceToken> createNonceAuthToken();

    CompletableFuture<HttpResponse> downloadPdfAsync(ReportParams params);

    CompletableFuture<TemporaryData> pushTemporaryData(JsonNode content, OffsetDateTime expires, WorkspaceKey workspaceKey);

    CompletableFuture<List<Report>> getReportsAsync(WorkspaceKey workspace, String type, Integer limit, Integer offset);

    CompletableFuture<List<Workspace>> getWorkspacesAsync();

    String getReportPdfDownloadUrl(ReportParams params);

    String getReportPreviewUrl(ReportParams params);


}
