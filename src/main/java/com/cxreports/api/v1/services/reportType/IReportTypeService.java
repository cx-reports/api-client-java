package com.cxreports.api.v1.services.reportType;

import com.cxreports.api.v1.models.ReportType;
import com.cxreports.api.v1.models.WorkspaceKey;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public interface IReportTypeService {
    CompletableFuture<ReportType[]> getReportTypes(WorkspaceKey workspaceKey) throws JsonProcessingException, URISyntaxException;
}
