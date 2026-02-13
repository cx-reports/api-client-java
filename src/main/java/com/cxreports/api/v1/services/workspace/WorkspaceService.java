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
        if (workspace == null) {
            return getDefaultWorkspaceId();
        }

        if (workspace.getId() != null) {
            return String.valueOf(workspace.getId());
        }

        String code = workspace.getCode();
        if (code != null && !code.isBlank()) {
            return code;
        }

        return getDefaultWorkspaceId();
    }


    @Override
    public String getDefaultWorkspaceId() {
        if (defaultWorkspaceId != null)
            return defaultWorkspaceId.toString();
        else if (defaultWorkspaceCode != null &&  !defaultWorkspaceCode.trim().isBlank()) {
            return defaultWorkspaceCode;
        } else throw new MissingWorkspaceException();
    }
}
