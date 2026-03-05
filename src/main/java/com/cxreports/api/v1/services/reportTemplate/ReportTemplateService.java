package com.cxreports.api.v1.services.reportTemplate;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.ReportTemplate;
import com.cxreports.api.v1.models.WorkspaceKey;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public class ReportTemplateService implements IReportTemplateService {
    private final IWorkspaceService workspaceService;
    private final IUriService uriService;
    private final IApiService apiService;

    public ReportTemplateService(IWorkspaceService workspaceService, IUriService uriService, IApiService apiService) {
        this.workspaceService = workspaceService;
        this.uriService = uriService;
        this.apiService = apiService;
    }

    @Override
    public CompletableFuture<ReportTemplate[]> getReportTemplates(WorkspaceKey workspaceKey) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        return apiService.sendGetArrayAsyncJSON(uriService.resolveTemplatesPath(workspaceId), ReportTemplate.class);
    }
}
