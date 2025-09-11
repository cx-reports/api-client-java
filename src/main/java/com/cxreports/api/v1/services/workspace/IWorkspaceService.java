package com.cxreports.api.v1.services.workspace;

import com.cxreports.api.v1.models.Workspace;
import com.cxreports.api.v1.models.WorkspaceKey;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public interface IWorkspaceService {
    CompletableFuture<Workspace[]> getWorkspacesAsync() throws URISyntaxException;
    String getWorkspaceId(WorkspaceKey workspace);
    String getDefaultWorkspaceId();
}
