package com.cxreports.api.v1.services.workspace;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.exceptions.MissingWorkspaceException;
import com.cxreports.api.v1.models.Workspace;
import com.cxreports.api.v1.models.WorkspaceKey;
import com.cxreports.api.v1.services.util.uri.IUriService;

import java.net.URISyntaxException;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class WorkspaceService implements IWorkspaceService {
    private final IApiService apiService;
    private final IUriService uriService;

    private final Integer defaultWorkspaceId;
    private final String defaultWorkspaceCode;

    public WorkspaceService(IApiService apiService, IUriService uriService, Integer defaultWorkspaceId, String defaultWorkspaceCode) {
        this.apiService = apiService;
        this.uriService = uriService;
        this.defaultWorkspaceId = defaultWorkspaceId;
        this.defaultWorkspaceCode = defaultWorkspaceCode;
    }

    @Override
    public CompletableFuture<Workspace[]> getWorkspacesAsync() throws URISyntaxException {
        return apiService.sendGetArrayAsyncJSON(uriService.resolveWorkspacesPath(), Workspace.class);
    }

    @Override
    public String getWorkspaceId(WorkspaceKey workspace) {
        return Optional.ofNullable(workspace)
                .map(w -> Optional.ofNullable(w.getId())
                        .map(String::valueOf)
                        .orElse(w.getCode()))
                .orElseGet(this::getDefaultWorkspaceId);
    }

    @Override
    public String getDefaultWorkspaceId() {
        if (defaultWorkspaceId != null)
            return defaultWorkspaceId.toString();
        else if (!defaultWorkspaceCode.isBlank()) {
            return defaultWorkspaceCode;
        } else throw new MissingWorkspaceException();
    }
}
