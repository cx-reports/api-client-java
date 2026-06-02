package com.cxreports.api.v1;

import com.cxreports.api.base.services.api.ApiService;
import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.*;
import com.cxreports.api.v1.services.export.ExportService;
import com.cxreports.api.v1.services.export.IExportService;
import com.cxreports.api.v1.services.job.IJobService;
import com.cxreports.api.v1.services.job.JobService;
import com.cxreports.api.v1.services.nonce.INonceService;
import com.cxreports.api.v1.services.nonce.NonceService;
import com.cxreports.api.v1.services.report.IReportService;
import com.cxreports.api.v1.services.report.ReportService;
import com.cxreports.api.v1.services.reportTemplate.IReportTemplateService;
import com.cxreports.api.v1.services.reportTemplate.ReportTemplateService;
import com.cxreports.api.v1.services.reportType.IReportTypeService;
import com.cxreports.api.v1.services.reportType.ReportTypeService;
import com.cxreports.api.v1.services.tempData.ITempDataService;
import com.cxreports.api.v1.services.theme.IThemeService;
import com.cxreports.api.v1.services.theme.ThemeService;
import com.cxreports.api.v1.services.tempData.TempDataService;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.util.uri.UriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import com.cxreports.api.v1.services.workspace.WorkspaceService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.time.OffsetDateTime;
import java.util.concurrent.CompletableFuture;

public class CxReportsClient implements IClient {
    private final IApiService apiService;
    private final IUriService uriService;
    private final IReportService reportService;
    private final IWorkspaceService workspaceService;
    private final ITempDataService tempDataService;
    private final INonceService nonceService;
    private final IExportService exportService;
    private final IReportTypeService reportTypeService;
    private final IThemeService themeService;
    private final IReportTemplateService reportTemplateService;
    private final IJobService jobService;

    /**
     * Constructs a new CxReportsClient with the specified configuration.
     *
     * @param baseUrl the base URL of the CxReports API (e.g., "<a href="https://api.cxreports.com">https://api.cxreports.com</a>")
     * @param authToken the authentication token for API requests generated via the CxReports client in the user settings
     * @param defaultWorkspaceId the default workspace ID to use when none is specified (may be null if a code is provided)
     * @param defaultWorkspaceCode the default workspace code as fallback identifier
     * @param defaultTimezone the default timezone for date/time operations (e.g., "UTC", "America/New_York")
     * @param httpClient the HTTP client instance to use for network requests
     * @throws IllegalArgumentException if any required parameter is null or invalid
     */
    public CxReportsClient(String baseUrl, String authToken, Integer defaultWorkspaceId, String defaultWorkspaceCode, String defaultTimezone, HttpClient httpClient) {
        this.apiService = new ApiService(authToken, httpClient);
        this.uriService = new UriService(baseUrl);
        this.workspaceService = new WorkspaceService(apiService, uriService, defaultWorkspaceId, defaultWorkspaceCode);
        this.reportService = new ReportService(workspaceService, apiService, uriService, defaultTimezone);
        this.tempDataService = new TempDataService(apiService, uriService);
        this.nonceService = new NonceService(apiService, uriService);
        this.exportService = new ExportService(workspaceService, apiService, uriService, reportService);
        this.themeService = new ThemeService(workspaceService, uriService, apiService);
        this.reportTemplateService = new ReportTemplateService(workspaceService, uriService, apiService);
        this.reportTypeService = new ReportTypeService(workspaceService, uriService, apiService);
        this.jobService = new JobService(workspaceService, apiService, uriService);
    }


    @Override
    public CompletableFuture<NonceToken> createNonceAuthToken() throws URISyntaxException {
        return nonceService.createNonceAuthToken();
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> downloadPdfAsync(ReportParams params) throws JsonProcessingException, URISyntaxException {
        return exportService.downloadPdf(params);
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> exportDocument(ReportParams params) throws JsonProcessingException, URISyntaxException {
        return exportService.exportDocument(params);
    }

    @Override
    public CompletableFuture<TemporaryDataResponse> pushTemporaryData(JsonNode content, OffsetDateTime expires, WorkspaceKey workspaceKey) throws URISyntaxException {
        var data = new TemporaryDataCreate(content, expires);
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        return tempDataService.pushTemporaryData(data, workspaceId);
    }

    @Override
    public CompletableFuture<Report[]> getReportsAsync(WorkspaceKey workspaceKey, String type) throws URISyntaxException {
        return reportService.getReportsAsync(workspaceService.getWorkspaceId(workspaceKey), type);
    }

    @Override
    public CompletableFuture<ReportPage[]> getReportPages(WorkspaceKey workspaceKey, ReportKey report) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        String reportId = reportService.getReportId(report);
        return reportService.getReportPagesAsync(workspaceId, reportId);
    }

    @Override
    public CompletableFuture<Workspace[]> getWorkspacesAsync() throws URISyntaxException {
        return workspaceService.getWorkspacesAsync();
    }

    @Override
    public URI getReportPdfDownloadUrl(ReportParams params) throws JsonProcessingException, URISyntaxException {
        return reportService.getReportPdfDownloadUrlWithQuery(params);
    }

    @Override
    public URI getReportPreviewUrl(ReportParams params) throws JsonProcessingException, URISyntaxException {
        return reportService.getReportPreviewUrl(params);
    }

    @Override
    public CompletableFuture<AsyncExportResponse> startDocumentExport(WorkspaceKey workspaceKey, ReportKey reportKey, ExportParams params) throws URISyntaxException {
        return exportService.exportDocumentAsync(workspaceKey, reportKey, params);
    }

    @Override
    public CompletableFuture<ReportExportStatusResponse> getExportStatus(WorkspaceKey workspaceKey, Integer tempFileId) throws URISyntaxException {
        return exportService.getExportStatus(workspaceKey, tempFileId);
    }

    @Override
    public CompletableFuture<HttpResponse<byte[]>> downloadCompletedFile(WorkspaceKey workspaceKey, Integer tempFileId) throws URISyntaxException {
        return exportService.downloadCompletedFile(workspaceKey, tempFileId);
    }

    @Override
    public CompletableFuture<ReportType[]> getReportTypes(WorkspaceKey workspaceKey) throws URISyntaxException, JsonProcessingException {
        return reportTypeService.getReportTypes(workspaceKey);
    }

    @Override
    public CompletableFuture<Theme[]> getThemes(WorkspaceKey workspaceKey) throws URISyntaxException {
        return themeService.getThemes(workspaceKey);
    }

    @Override
    public CompletableFuture<ReportTemplate[]> getReportTemplates(WorkspaceKey workspaceKey) throws URISyntaxException {
        return reportTemplateService.getReportTemplates(workspaceKey);
    }

    @Override
    public CompletableFuture<Job[]> getJobs(WorkspaceKey workspaceKey) throws URISyntaxException {
        return jobService.getJobs(workspaceKey);
    }

    @Override
    public CompletableFuture<JobRun> startNewJobRun(JobParams params, JobRunRequest request) throws URISyntaxException {
        return jobService.startNewJobRun(params, request);
    }

    @Override
    public CompletableFuture<JobRunStatus> getJobRunStatus(JobParams params) throws URISyntaxException {
        return jobService.getJobRunStatus(params);
    }

    @Override
    public CompletableFuture<AsyncReportGenerationResponse> generateReviewDocument(JobParams params) throws URISyntaxException {
        return jobService.generateReviewDocument(params);
    }

    @Override
    public CompletableFuture<Boolean> jobRunDeliver(JobParams params) throws URISyntaxException {
        return jobService.deliver(params);
    }
}
