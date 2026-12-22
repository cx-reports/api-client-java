package com.cxreports.api.v1.services.util.uri;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;

public interface IUriService {
    URI resolveEndpointUrl(String endpointPath) throws URISyntaxException;

    URI resolveEndpointUrlWithQuery(String endpointPath, Map<String, Object> query) throws URISyntaxException;

    URI resolveReportsPath(String workspaceId) throws URISyntaxException;

    URI resolveReportsPath(String workspaceId, Map<String, Object> query) throws URISyntaxException;

    URI resolveReportPagesPath(String workspaceId, String reportId) throws URISyntaxException;

    URI resolveWorkspacesPath() throws URISyntaxException;

    URI resolveNoncePath() throws URISyntaxException;

    URI resolvePdfPathWithQuery(String workspaceId, String reportId, Map<String, Object> query) throws URISyntaxException;

    URI resolvePdfPath(String workspaceId, String reportId) throws URISyntaxException;

    URI resolveExportPath(String workspaceId, String reportId) throws URISyntaxException;

    URI resolveExportStatusPath(String workspaceId, Integer tempFieldId) throws URISyntaxException;

    URI resolveExportContentDownloadPath(String workspaceId, Integer tempFieldId) throws URISyntaxException;

    URI resolveTempDataPath(String workspaceId) throws URISyntaxException;

    URI resolvePreviewPath(String workspaceId, String reportId, Map<String, Object> query) throws URISyntaxException;

    URI resolveReportTypesPath(String workspaceId) throws URISyntaxException;

    URI resolveThemesPath(String workspaceId) throws URISyntaxException;

    URI resolveTemplatesPath(String workspaceId) throws URISyntaxException;

    URI resolveJobsPath(String workspaceId) throws URISyntaxException;

    URI resolveJobDeliveryPath(String workspaceId, String jobId, Integer runId) throws URISyntaxException;

    URI resolveJobReviewDocumentPath(String workspaceId, String jobId, Integer runId) throws URISyntaxException;

    URI resolveJobRunEntriesPath(String workspaceId, String jobId, Integer runId, Map<String, Object> query) throws URISyntaxException;

    URI resolveJobCancelPath(String workspaceId, String jobId, Integer runId) throws URISyntaxException;

    URI resolveJobRunStatusPath(String workspaceId, String jobId, Integer runId) throws URISyntaxException;

    URI resolveJobRunsPath(String workspaceId, String jobId) throws URISyntaxException;
}
