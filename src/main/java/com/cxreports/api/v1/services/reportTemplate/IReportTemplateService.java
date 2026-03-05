package com.cxreports.api.v1.services.reportTemplate;

import com.cxreports.api.v1.models.ReportTemplate;
import com.cxreports.api.v1.models.WorkspaceKey;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public interface IReportTemplateService {
    /**
     * Retrieves all report templates available in the specified workspace.
     *
     * @param workspaceKey the workspace identifier (ID or code); if {@code null}, the default workspace is used
     * @return a CompletableFuture containing an array of {@link ReportTemplate} (code, name, id)
     * @throws URISyntaxException if the templates endpoint URI is malformed
     */
    CompletableFuture<ReportTemplate[]> getReportTemplates(WorkspaceKey workspaceKey) throws URISyntaxException;
}
