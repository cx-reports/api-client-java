package com.cxreports.api.v1.services.theme;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.Theme;
import com.cxreports.api.v1.models.WorkspaceKey;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public class ThemeService implements IThemeService {
    private final IWorkspaceService workspaceService;
    private final IUriService uriService;
    private final IApiService apiService;

    public ThemeService(IWorkspaceService workspaceService, IUriService uriService, IApiService apiService) {
        this.workspaceService = workspaceService;
        this.uriService = uriService;
        this.apiService = apiService;
    }

    @Override
    public CompletableFuture<Theme[]> getThemes(WorkspaceKey workspaceKey) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        return apiService.sendGetArrayAsyncJSON(uriService.resolveThemesPath(workspaceId), Theme.class);
    }
}
