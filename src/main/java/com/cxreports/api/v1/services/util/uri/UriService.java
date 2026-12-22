package com.cxreports.api.v1.services.util.uri;

import com.cxreports.api.util.UriBuilder;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;


public class UriService implements IUriService {
    private final static String API_PATH = "/api/v1/";
    private final static String NONCE = "nonce-tokens";
    private final static String PDF = "ws/%s/reports/%s/pdf";
    private final static String TEMP_DATA = "ws/%s/temporary-data";
    private final static String REPORTS = "ws/%s/reports";
    private final static String REPORT_PAGES = "ws/%s/reports/%s/pages";
    private final static String WORKSPACES = "workspaces";
    private final static String PREVIEW = "ws/%s/reports/%s/preview";
    private final static String EXPORT = "ws/%s/reports/%s/export";
    private final static String STATUS = "ws/%s/exports/%s/status";
    private final static String CONTENT = "ws/%s/exports/%s/content";
    private final static String REPORT_TYPES = "ws/%s/report-types";
    private final static String THEMES = "ws/%s/themes";
    private final static String TEMPLATES = "ws/%s/templates";
    private final static String JOB = "ws/%s/jobs";
    private final static String JOB_RUN = "ws/%s/jobs/%s/runs";
    private final static String JOB_STATUS = "ws/%s/jobs/%s/runs/%d/status";
    private final static String JOB_REVIEW = "ws/%s/jobs/%s/runs/%d/generate-review-document";
    private final static String JOB_DELIVER = "ws/%s/jobs/%s/runs/%d/deliver";
    private final static String JOB_ENTRIES = "ws/%s/jobs/%s/runs/%d/entries";
    private final static String JOB_CANCEL = "ws/%s/jobs/%s/runs/%d/cancel";

    private final String baseUrl;

    public UriService(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    @Override
    public URI resolveEndpointUrlWithQuery(String endpointPath, Map<String, Object> query) throws URISyntaxException {
        return UriBuilder.getUri(baseUrl, API_PATH, endpointPath, query);
    }

    @Override
    public URI resolveEndpointUrl(String endpointPath) throws URISyntaxException {
        return UriBuilder.getUri(baseUrl, API_PATH, endpointPath, null);
    }

    @Override
    public URI resolveReportsPath(String workspaceId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(REPORTS, workspaceId));
    }

    @Override
    public URI resolveReportsPath(String workspaceId, Map<String, Object> query) throws URISyntaxException {
        return resolveEndpointUrlWithQuery(String.format(REPORTS, workspaceId), query);
    }

    @Override
    public URI resolveReportPagesPath(String workspaceId, String reportId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(REPORT_PAGES, workspaceId, reportId));
    }

    @Override
    public URI resolveWorkspacesPath() throws URISyntaxException {
        return resolveEndpointUrl(WORKSPACES);
    }

    @Override
    public URI resolveNoncePath() throws URISyntaxException {
        return resolveEndpointUrl(NONCE);
    }

    @Override
    public URI resolvePdfPathWithQuery(String workspaceId, String reportId, Map<String, Object> query) throws URISyntaxException {
        return resolveEndpointUrlWithQuery(String.format(PDF, workspaceId, reportId), query);
    }

    @Override
    public URI resolvePdfPath(String workspaceId, String reportId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(PDF, workspaceId, reportId));
    }

    @Override
    public URI resolveExportPath(String workspaceId, String reportId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(EXPORT, workspaceId, reportId));
    }

    @Override
    public URI resolveExportStatusPath(String workspaceId, Integer tempFieldId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(STATUS, workspaceId, tempFieldId));
    }

    @Override
    public URI resolveExportContentDownloadPath(String workspaceId, Integer tempFieldId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(CONTENT, workspaceId, tempFieldId));
    }

    @Override
    public URI resolveTempDataPath(String workspaceId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(TEMP_DATA, workspaceId));
    }

    @Override
    public URI resolvePreviewPath(String workspaceId, String reportId, Map<String, Object> query) throws URISyntaxException {
        // The preview is a page of the web app, not an API endpoint.
        return UriBuilder.getUri(baseUrl, "", String.format(PREVIEW, workspaceId, reportId), query);
    }

    @Override
    public URI resolveReportTypesPath(String workspaceId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(REPORT_TYPES, workspaceId));
    }

    @Override
    public URI resolveThemesPath(String workspaceId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(THEMES, workspaceId));
    }

    @Override
    public URI resolveTemplatesPath(String workspaceId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(TEMPLATES, workspaceId));
    }

    @Override
    public URI resolveJobsPath(String workspaceId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(JOB, workspaceId));
    }

    @Override
    public URI resolveJobDeliveryPath(String workspaceId, String jobId, Integer runId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(JOB_DELIVER, workspaceId, jobId, runId));
    }

    @Override
    public URI resolveJobReviewDocumentPath(String workspaceId, String jobId, Integer runId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(JOB_REVIEW, workspaceId, jobId, runId));
    }

    @Override
    public URI resolveJobRunEntriesPath(String workspaceId, String jobId, Integer runId, Map<String, Object> query) throws URISyntaxException {
        return resolveEndpointUrlWithQuery(String.format(JOB_ENTRIES, workspaceId, jobId, runId), query);
    }

    @Override
    public URI resolveJobCancelPath(String workspaceId, String jobId, Integer runId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(JOB_CANCEL, workspaceId, jobId, runId));
    }

    @Override
    public URI resolveJobRunStatusPath(String workspaceId, String jobId, Integer runId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(JOB_STATUS, workspaceId, jobId, runId));
    }

    @Override
    public URI resolveJobRunsPath(String workspaceId, String jobId) throws URISyntaxException {
        return resolveEndpointUrl(String.format(JOB_RUN, workspaceId, jobId));
    }
}