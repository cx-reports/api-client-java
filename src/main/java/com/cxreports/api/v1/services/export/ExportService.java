package com.cxreports.api.v1.services.export;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.AsyncExportResponse;
import com.cxreports.api.v1.models.ExportParams;
import com.cxreports.api.v1.models.ReportExportStatusResponse;
import com.cxreports.api.v1.models.ReportParams;
import com.cxreports.api.v1.services.report.IReportService;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.net.URISyntaxException;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class ExportService implements IExportService {
    private final IWorkspaceService workspaceService;
    private final IApiService apiService;
    private final IUriService uriService;
    private final IReportService reportService;

    public ExportService(IWorkspaceService workspaceService, IApiService apiService, IUriService uriService, IReportService reportService) {
        this.workspaceService = workspaceService;
        this.apiService = apiService;
        this.uriService = uriService;
        this.reportService = reportService;
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> downloadPdf(ReportParams params) throws JsonProcessingException, URISyntaxException {
        return apiService.sendGetAsyncDocument(reportService.getReportPdfDownloadUrlWithQuery(params));
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> exportDocument(ReportParams params) throws URISyntaxException, JsonProcessingException {
        return apiService.sendPostAsyncDocument(reportService.getReportPdfDownloadUrl(params), params.getQueryParams());
    }

    @Override
    public CompletableFuture<AsyncExportResponse> exportDocumentAsync(String workspaceId, String reportId, ExportParams params) throws URISyntaxException {
        return apiService.sendPostAsyncJSON(uriService.resolveExportPath(workspaceId, reportId), params, AsyncExportResponse.class);
    }

    @Override
    public CompletableFuture<ReportExportStatusResponse> getExportStatus(String workspaceId, Integer tempFileId) throws URISyntaxException {
        return apiService.sendGetAsyncJSON(uriService.resolveExportStatusPath(workspaceId, tempFileId), ReportExportStatusResponse.class);
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> downloadCompletedFile(String workspaceId, Integer tempFileId) throws URISyntaxException {
        return apiService.sendGetAsyncDocument(uriService.resolveExportContentDownloadPath(workspaceId, tempFileId));
    }
}
