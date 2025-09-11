package com.cxreports.api.v1;

import com.cxreports.api.v1.models.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpResponse;
import java.time.OffsetDateTime;
import java.util.concurrent.CompletableFuture;

public interface IClient {
    CompletableFuture<NonceToken> createNonceAuthToken() throws URISyntaxException;

    CompletableFuture<HttpResponse<byte[]>> downloadPdfAsync(ReportParams params) throws JsonProcessingException, URISyntaxException;

    CompletableFuture<TemporaryDataResponse> pushTemporaryData(JsonNode content, OffsetDateTime expires, WorkspaceKey workspaceKey) throws URISyntaxException;

    CompletableFuture<Report[]> getReportsAsync(WorkspaceKey workspace, String type, Integer limit, Integer offset) throws URISyntaxException;

    CompletableFuture<Workspace[]> getWorkspacesAsync() throws URISyntaxException;

    URI getReportPdfDownloadUrl(ReportParams params) throws JsonProcessingException, URISyntaxException;

    URI getReportPreviewUrl(ReportParams params) throws JsonProcessingException, URISyntaxException;

    CompletableFuture<AsyncExportResponse> startDocumentExport(WorkspaceKey workspaceKey, ReportKey reportKey, ExportParams params) throws URISyntaxException;

    CompletableFuture<ReportExportStatusResponse> getExportStatus(String workspaceId, Integer tempFileId) throws URISyntaxException;

    CompletableFuture<HttpResponse<byte[]>> downloadCompletedFile(String workspaceId, Integer tempFileId) throws URISyntaxException;
}
