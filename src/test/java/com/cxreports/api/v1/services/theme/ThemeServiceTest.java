package com.cxreports.api.v1.services.theme;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.Theme;
import com.cxreports.api.v1.models.WorkspaceKey;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ThemeServiceTest {

    @Mock
    private IWorkspaceService workspaceService;

    @Mock
    private IUriService uriService;

    @Mock
    private IApiService apiService;

    private ThemeService service;

    @BeforeEach
    void setup() {
        service = new ThemeService(workspaceService, uriService, apiService);
    }

    @Test
    void getThemes_ShouldReturnExpectedThemes() throws URISyntaxException {
        WorkspaceKey workspaceKey = new WorkspaceKey("workspace-code");
        String workspaceId = "456";
        URI expectedUri = new URI("https://api.test/ws/456/themes");

        Theme expected = new Theme(1, "DARK", "Dark theme");
        Theme[] expectedArray = new Theme[]{expected};

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn(workspaceId);
        when(uriService.resolveThemesPath(workspaceId)).thenReturn(expectedUri);
        when(apiService.sendGetArrayAsyncJSON(expectedUri, Theme.class))
                .thenReturn(CompletableFuture.completedFuture(expectedArray));

        Theme[] result = service.getThemes(workspaceKey).join();

        assertArrayEquals(expectedArray, result);

        verify(workspaceService).getWorkspaceId(workspaceKey);
        verify(uriService).resolveThemesPath(workspaceId);
        verify(apiService).sendGetArrayAsyncJSON(expectedUri, Theme.class);
        verifyNoMoreInteractions(workspaceService, uriService, apiService);
    }
}
