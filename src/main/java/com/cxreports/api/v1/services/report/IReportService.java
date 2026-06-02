package com.cxreports.api.v1.services.report;

import com.cxreports.api.v1.models.Report;
import com.cxreports.api.v1.models.ReportKey;
import com.cxreports.api.v1.models.ReportPage;
import com.cxreports.api.v1.models.ReportParams;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public interface IReportService {
    CompletableFuture<Report[]> getReportsAsync(String workspaceId, String type) throws URISyntaxException;
    CompletableFuture<ReportPage[]> getReportPagesAsync(String workspaceId, String reportIdOrTypeCode) throws URISyntaxException;
    URI getReportPreviewUrl(ReportParams params) throws JsonProcessingException, URISyntaxException;
    URI getReportPdfDownloadUrl(ReportParams params) throws JsonProcessingException, URISyntaxException;
    URI getReportPdfDownloadUrlWithQuery(ReportParams params) throws JsonProcessingException, URISyntaxException;

    String getReportId(ReportKey report);
}
