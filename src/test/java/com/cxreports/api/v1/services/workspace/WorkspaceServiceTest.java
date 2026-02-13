package com.cxreports.api.v1.services.workspace;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.exceptions.MissingWorkspaceException;
import com.cxreports.api.v1.models.Workspace;
import com.cxreports.api.v1.models.WorkspaceKey;
import com.cxreports.api.v1.services.util.uri.IUriService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WorkspaceServiceTest {

    @Mock
    private IApiService mockApiService;

    @Mock
    private IUriService mockUriService;

    private WorkspaceService workspaceService;

    private static final Integer DEFAULT_WORKSPACE_ID = 123;
    private static final String DEFAULT_WORKSPACE_CODE = "DEFAULT_CODE";
    private static final String TEST_URI = "https://api.example.com/workspaces";

    @BeforeEach
    void setUp() {
        workspaceService = new WorkspaceService(
                mockApiService,
                mockUriService,
                DEFAULT_WORKSPACE_ID,
                DEFAULT_WORKSPACE_CODE
        );
    }


    @Test
    void getWorkspacesAsync_Success_ReturnsWorkspaceArray() throws Exception {
        URI uri = new URI(TEST_URI);
        Workspace[] expectedWorkspaces = {
                createWorkspace(1, "Workspace 1", "WS1"),
                createWorkspace(2, "Workspace 2", "WS2"),
                createWorkspace(3, "Workspace 3", "WS3")
        };

        when(mockUriService.resolveWorkspacesPath()).thenReturn(uri);
        when(mockApiService.sendGetArrayAsyncJSON(uri, Workspace.class))
                .thenReturn(CompletableFuture.completedFuture(expectedWorkspaces));

        Workspace[] actual = workspaceService.getWorkspacesAsync().get();

        assertArrayEquals(expectedWorkspaces, actual);

        verify(mockUriService).resolveWorkspacesPath();
        verify(mockApiService).sendGetArrayAsyncJSON(uri, Workspace.class);
    }

    @Test
    void getWorkspacesAsync_EmptyArray_ReturnsEmptyArray() throws Exception {
        URI uri = new URI(TEST_URI);
        Workspace[] emptyArray = new Workspace[0];

        when(mockUriService.resolveWorkspacesPath()).thenReturn(uri);
        when(mockApiService.sendGetArrayAsyncJSON(uri, Workspace.class))
                .thenReturn(CompletableFuture.completedFuture(emptyArray));

        Workspace[] actual = workspaceService.getWorkspacesAsync().get();

        assertArrayEquals(emptyArray, actual);
        verify(mockUriService).resolveWorkspacesPath();
        verify(mockApiService).sendGetArrayAsyncJSON(uri, Workspace.class);
    }

    @Test
    void getWorkspacesAsync_ApiServiceFails_ReturnsFailedFuture() throws Exception {
        URI uri = new URI(TEST_URI);
        RuntimeException expected = new RuntimeException("API Error");

        when(mockUriService.resolveWorkspacesPath()).thenReturn(uri);
        when(mockApiService.sendGetArrayAsyncJSON(uri, Workspace.class))
                .thenReturn(CompletableFuture.failedFuture(expected));

        CompletableFuture<Workspace[]> future = workspaceService.getWorkspacesAsync();

        ExecutionException ex = assertThrows(ExecutionException.class, future::get);
        assertEquals(expected, ex.getCause());

        verify(mockUriService).resolveWorkspacesPath();
        verify(mockApiService).sendGetArrayAsyncJSON(uri, Workspace.class);
    }

    @Test
    void getWorkspacesAsync_UriServiceThrowsException_PropagatesException() throws URISyntaxException {
        URISyntaxException expected = new URISyntaxException("invalid", "Invalid URI");
        when(mockUriService.resolveWorkspacesPath()).thenThrow(expected);

        URISyntaxException ex = assertThrows(URISyntaxException.class,
                workspaceService::getWorkspacesAsync);
        assertEquals(expected, ex);

        verify(mockUriService).resolveWorkspacesPath();
        verifyNoInteractions(mockApiService);
    }


    @Test
    void getWorkspaceId_WithId_ReturnsIdAsString() {
        WorkspaceKey workspace = new WorkspaceKey(456, null);
        assertEquals("456", workspaceService.getWorkspaceId(workspace));
        verifyNoInteractions(mockApiService, mockUriService);
    }

    @Test
    void getWorkspaceId_WithCode_ReturnsCode() {
        WorkspaceKey workspace = new WorkspaceKey(null, "CUSTOM_CODE");
        assertEquals("CUSTOM_CODE", workspaceService.getWorkspaceId(workspace));
        verifyNoInteractions(mockApiService, mockUriService);
    }

    @Test
    void getWorkspaceId_WithIdAndCode_PrefersId() {
        WorkspaceKey workspace = new WorkspaceKey(789, "SOME_CODE");
        assertEquals("789", workspaceService.getWorkspaceId(workspace));
        verifyNoInteractions(mockApiService, mockUriService);
    }

    @Test
    void getWorkspaceId_NullWorkspace_ReturnsDefault() {
        assertEquals(DEFAULT_WORKSPACE_ID.toString(), workspaceService.getWorkspaceId(null));
    }

    @Test
    void getWorkspaceId_NullIdAndNullCode_ReturnsDefault() {
        WorkspaceKey workspace = new WorkspaceKey(null, null);
        assertEquals(DEFAULT_WORKSPACE_ID.toString(), workspaceService.getWorkspaceId(workspace));
    }

    @Test
    void getWorkspaceId_NullIdAndBlankCode_ReturnsDefault() {
        WorkspaceKey workspace = new WorkspaceKey(null, "   ");
        assertEquals(DEFAULT_WORKSPACE_ID.toString(), workspaceService.getWorkspaceId(workspace));
    }


    @Test
    void getDefaultWorkspaceId_WithId_ReturnsIdAsString() {
        assertEquals(DEFAULT_WORKSPACE_ID.toString(), workspaceService.getDefaultWorkspaceId());
    }

    @Test
    void getDefaultWorkspaceId_WithCodeOnly_ReturnsCode() {
        WorkspaceService service = new WorkspaceService(mockApiService, mockUriService, null, "FALLBACK_CODE");
        assertEquals("FALLBACK_CODE", service.getDefaultWorkspaceId());
    }

    @Test
    void getDefaultWorkspaceId_NoDefaults_ThrowsMissingWorkspaceException() {
        WorkspaceService service = new WorkspaceService(mockApiService, mockUriService, null, "");
        assertThrows(MissingWorkspaceException.class, service::getDefaultWorkspaceId);

        WorkspaceService serviceWithWhitespace = new WorkspaceService(mockApiService, mockUriService, null, "   ");
        assertThrows(MissingWorkspaceException.class, serviceWithWhitespace::getDefaultWorkspaceId);
    }

    @Test
    void getDefaultWorkspaceId_PrefersIdOverCode() {
        WorkspaceService service = new WorkspaceService(mockApiService, mockUriService, 999, "CODE_NOT_USED");
        assertEquals("999", service.getDefaultWorkspaceId());
    }


    @Test
    void constructor_AllowsValidConstruction() {
        WorkspaceService service = new WorkspaceService(mockApiService, mockUriService, 100, "CODE");
        assertNotNull(service);
        assertEquals("100", service.getDefaultWorkspaceId());
    }

    @Test
    void constructor_NullIdUsesCode() {
        WorkspaceService service = new WorkspaceService(mockApiService, mockUriService, null, "CODE_ONLY");
        assertEquals("CODE_ONLY", service.getDefaultWorkspaceId());
    }

    @Test
    void constructor_NullIdAndCode_ThrowsOnGetDefaultWorkspaceId() {
        WorkspaceService service = new WorkspaceService(mockApiService, mockUriService, null, null);
        assertThrows(MissingWorkspaceException.class, service::getDefaultWorkspaceId);
    }


    private Workspace createWorkspace(Integer id, String name, String code) {
        return new Workspace(id, name, code, null);
    }
}
