package com.cxreports.api.v1.services.report;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.exceptions.ApiException;
import com.cxreports.api.util.ObjectMapperUtility;
import com.cxreports.api.v1.models.Report;
import com.cxreports.api.v1.models.ReportKey;
import com.cxreports.api.v1.models.ReportPage;
import com.cxreports.api.v1.models.ReportParams;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ReportService implements IReportService {
    private final IWorkspaceService workspaceService;
    private final IApiService apiService;
    private final IUriService uriService;
    private final ObjectMapperUtility objectMapper;
    private final String defaultTimezone;

    public ReportService(IWorkspaceService workspaceService, IApiService apiService, IUriService uriService, String defaultTimezone) {
        this.workspaceService = workspaceService;
        this.apiService = apiService;
        this.uriService = uriService;
        this.defaultTimezone = defaultTimezone;
        this.objectMapper = ObjectMapperUtility.getInstance();
    }

    @Override
    public CompletableFuture<Report[]> getReportsAsync(String workspaceId, String type) throws URISyntaxException {
        if (type == null || type.isBlank()) {
            return apiService.sendGetArrayAsyncJSON(uriService.resolveReportsPath(workspaceId), Report.class);
        }
        Map<String, Object> query = new HashMap<>();
        query.put("type", type);
        return apiService.sendGetArrayAsyncJSON(uriService.resolveReportsPath(workspaceId, query), Report.class);
    }

    @Override
    public CompletableFuture<ReportPage[]> getReportPagesAsync(String workspaceId, String reportIdOrTypeCode) throws URISyntaxException {
        return apiService.sendGetArrayAsyncJSON(uriService.resolveReportPagesPath(workspaceId, reportIdOrTypeCode), ReportPage.class);
    }

    @Override
    public URI getReportPreviewUrl(ReportParams params) throws JsonProcessingException, URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(params.getWorkspace());
        String reportId = getReportId(params.getReport());
        var query = objectMapper.mapQueryParams(params.getQueryParams(), this.defaultTimezone);
        return uriService.resolvePreviewPath(workspaceId, reportId, query);
    }

    @Override
    public URI getReportPdfDownloadUrl(ReportParams params) throws JsonProcessingException, URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(params.getWorkspace());
        String reportId = getReportId(params.getReport());
        return uriService.resolvePdfPath(workspaceId, reportId);
    }

    @Override
    public URI getReportPdfDownloadUrlWithQuery(ReportParams params) throws JsonProcessingException, URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(params.getWorkspace());
        String reportId = getReportId(params.getReport());
        var query = objectMapper.mapQueryParams(params.getQueryParams(), defaultTimezone);
        return uriService.resolvePdfPathWithQuery(workspaceId, reportId, query);
    }

    @Override
    public String getReportId(ReportKey report) {
        return Optional.ofNullable(report)
                .map(r -> Optional.ofNullable(r.getId())
                        .map(String::valueOf)
                        .orElse(r.getTypeCode()))
                .orElseThrow(() -> new ApiException(
                        "Invalid report identification. Missing reportId and reportType."
                ));
    }
}
