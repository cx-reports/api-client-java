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
    private final static String WORKSPACES = "workspaces";
    private final static String PREVIEW = "ws/%s/reports/%s/preview";
    private final static String EXPORT = "ws/%s/reports/%s/export";
    private final static String STATUS = "ws/%s/exports/%s/status";
    private final static String CONTENT = "ws/%s/exports/%s/content";
    private final static String REPORT_TYPES = "ws/%s/report-types";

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
        return resolveEndpointUrlWithQuery(String.format(PREVIEW, workspaceId, reportId), query);
    }

    @Override
    public URI resolveReportTypesPath(String workspaceId) throws URISyntaxException {
        return resolveEndpointUrl(String.format( REPORT_TYPES, workspaceId));
    }
}