package com.cxreports.api.v1.services.export;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.util.ObjectMapperUtility;
import com.cxreports.api.v1.models.*;
import com.cxreports.api.v1.services.report.IReportService;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.net.URISyntaxException;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class ExportService implements IExportService {
    private final IWorkspaceService workspaceService;
    private final IApiService apiService;
    private final IUriService uriService;
    private final IReportService reportService;
    private final String defaultTimezone;
    private final ObjectMapperUtility objectMapper = ObjectMapperUtility.getInstance();

    public ExportService(IWorkspaceService workspaceService, IApiService apiService, IUriService uriService, IReportService reportService, String defaultTimezone) {
        this.workspaceService = workspaceService;
        this.apiService = apiService;
        this.uriService = uriService;
        this.reportService = reportService;
        this.defaultTimezone = defaultTimezone;
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> downloadPdf(ReportParams params) throws JsonProcessingException, URISyntaxException {
        return apiService.sendGetAsyncDocument(reportService.getReportPdfDownloadUrlWithQuery(params));
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> exportDocument(ReportParams params) throws URISyntaxException, JsonProcessingException {
        ReportQueryParams query = params.getQueryParams();
        if (query == null) {
            return exportDocument(params.getWorkspace(), params.getReport(), null);
        }
        if (query.getTempDataId() != null) {
            throw new IllegalArgumentException("exportDocument does not support tempDataId. Pass the data itself, or use downloadPdfAsync or startDocumentExport.");
        }
        return exportDocument(params.getWorkspace(), params.getReport(), new ReportExportRequest.Builder()
                .params(query.getParams())
                .data(query.getData())
                .lang(query.getLang())
                .timezone(query.getTimezone())
                .format(query.getFormat())
                .includeAttachments(query.getIncludeAttachments())
                .template(query.getTemplate())
                .theme(query.getTheme())
                .accessible(query.getAccessible())
                .build());
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> exportDocument(WorkspaceKey workspaceKey, ReportKey reportKey, ReportExportRequest request) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        String reportId = reportService.getReportId(reportKey);
        ObjectNode body = objectMapper.toObjectNode(request == null ? Map.of() : request);
        if (body.path("timezone").asText().isBlank() && defaultTimezone != null && !defaultTimezone.isBlank()) {
            body.put("timezone", defaultTimezone);
        }
        return apiService.sendPostAsyncDocument(uriService.resolvePdfPath(workspaceId, reportId), body);
    }

    @Override
    public CompletableFuture<AsyncExportResponse> exportDocumentAsync(WorkspaceKey workspaceKey, ReportKey reportKey, ExportParams params) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        String reportId = reportService.getReportId(reportKey);
        return apiService.sendPostAsyncJSON(uriService.resolveExportPath(workspaceId, reportId), params, AsyncExportResponse.class);
    }

    @Override
    public CompletableFuture<ReportExportStatusResponse> getExportStatus(WorkspaceKey workspaceKey, Integer tempFileId) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        return apiService.sendGetAsyncJSON(uriService.resolveExportStatusPath(workspaceId, tempFileId), ReportExportStatusResponse.class);
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> downloadCompletedFile(WorkspaceKey workspaceKey, Integer tempFileId) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        return apiService.sendGetAsyncDocument(uriService.resolveExportContentDownloadPath(workspaceId, tempFileId));
    }
}
