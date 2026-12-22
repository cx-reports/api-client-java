package com.cxreports.api.v1.services.export;

import com.cxreports.api.v1.models.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.net.URISyntaxException;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public interface IExportService {
    CompletableFuture<HttpResponse<byte[]>> downloadPdf(ReportParams params) throws JsonProcessingException, URISyntaxException;
    CompletableFuture<HttpResponse<byte[]>> exportDocument(ReportParams params) throws URISyntaxException, JsonProcessingException;
    CompletableFuture<HttpResponse<byte[]>> exportDocument(WorkspaceKey workspaceKey, ReportKey reportKey, ReportExportRequest request) throws URISyntaxException;
    CompletableFuture<AsyncExportResponse> exportDocumentAsync(WorkspaceKey workspaceKey, ReportKey reportKey,ExportParams params) throws URISyntaxException;
    CompletableFuture<ReportExportStatusResponse> getExportStatus(WorkspaceKey workspaceKey, Integer tempFileId) throws URISyntaxException;
    CompletableFuture<HttpResponse<byte[]>> downloadCompletedFile(WorkspaceKey workspaceKey, Integer tempFileId) throws URISyntaxException;
}
