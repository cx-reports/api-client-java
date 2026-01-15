package com.cxreports.api.v1.services.reportType;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.util.ObjectMapperUtility;
import com.cxreports.api.v1.models.Report;
import com.cxreports.api.v1.models.ReportType;
import com.cxreports.api.v1.models.WorkspaceKey;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public class ReportTypeService implements IReportTypeService{
    private final IWorkspaceService workspaceService;
    private final IUriService uriService;
    private final IApiService apiService;

    public ReportTypeService(IWorkspaceService workspaceService, IUriService uriService, ObjectMapperUtility objectMapper, IApiService apiService) {
        this.workspaceService = workspaceService;
        this.uriService = uriService;
        this.apiService = apiService;
    }

    @Override
    public CompletableFuture<ReportType[]> getReportTypes(WorkspaceKey workspaceKey) throws JsonProcessingException, URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        return apiService.sendGetArrayAsyncJSON(uriService.resolveReportsPath(workspaceId), ReportType.class);
    }
}
