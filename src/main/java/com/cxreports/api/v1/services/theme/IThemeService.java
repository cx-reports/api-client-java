package com.cxreports.api.v1.services.theme;

import com.cxreports.api.v1.models.Theme;
import com.cxreports.api.v1.models.WorkspaceKey;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public interface IThemeService {
    /**
     * Retrieves all themes available in the specified workspace.
     *
     * @param workspaceKey the workspace identifier (ID or code); if {@code null}, the default workspace is used
     * @return a CompletableFuture containing an array of {@link Theme} (code, name, id)
     * @throws URISyntaxException if the themes endpoint URI is malformed
     */
    CompletableFuture<Theme[]> getThemes(WorkspaceKey workspaceKey) throws URISyntaxException;
}
