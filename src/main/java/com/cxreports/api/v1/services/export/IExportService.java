package com.cxreports.api.v1.services.export;

import com.cxreports.api.v1.models.AsyncExportResponse;
import com.cxreports.api.v1.models.ExportParams;
import com.cxreports.api.v1.models.ReportExportStatusResponse;
import com.cxreports.api.v1.models.ReportParams;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.net.URISyntaxException;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public interface IExportService {
    CompletableFuture<HttpResponse<byte[]>> downloadPdf(ReportParams params) throws JsonProcessingException, URISyntaxException;

    CompletableFuture<HttpResponse<byte[]>> exportDocument(ReportParams params) throws URISyntaxException, JsonProcessingException;

    CompletableFuture<AsyncExportResponse> exportDocumentAsync(String workspaceId, String reportId,ExportParams params) throws URISyntaxException;

    CompletableFuture<ReportExportStatusResponse> getExportStatus(String workspaceId, Integer tempFileId) throws URISyntaxException;

    CompletableFuture<HttpResponse<byte[]>> downloadCompletedFile(String workspaceId, Integer tempFileId) throws URISyntaxException;


}
