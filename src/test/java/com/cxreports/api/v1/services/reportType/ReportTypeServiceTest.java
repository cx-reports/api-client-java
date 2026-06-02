package com.cxreports.api.v1.services.reportType;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.ReportType;
import com.cxreports.api.v1.models.WorkspaceKey;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReportTypeServiceTest {

    @Mock
    private IWorkspaceService workspaceService;

    @Mock
    private IUriService uriService;

    @Mock
    private IApiService apiService;

    private ReportTypeService service;

    @BeforeEach
    void setup() {
        service = new ReportTypeService(workspaceService, uriService, apiService);
    }

    @Test
    void getReportTypes_ShouldReturnExpectedReportTypes()
            throws JsonProcessingException, URISyntaxException {

        WorkspaceKey workspaceKey = new WorkspaceKey("workspace-code");
        String workspaceId = "123";
        URI expectedUri = new URI("https://api.test/workspaces/123/report-types");

        ReportType expected = new ReportType(
                10,
                "Sales",
                "Sales reports",
                "SALES",
                100,
                "Default Sales Report"
        );

        ReportType[] expectedArray = new ReportType[]{ expected };

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn(workspaceId);
        when(uriService.resolveReportTypesPath(workspaceId)).thenReturn(expectedUri);
        when(apiService.sendGetArrayAsyncJSON(expectedUri, ReportType.class))
                .thenReturn(CompletableFuture.completedFuture(expectedArray));

        ReportType[] result = service.getReportTypes(workspaceKey).join();

        assertArrayEquals(expectedArray, result);

        verify(workspaceService).getWorkspaceId(workspaceKey);
        verify(uriService).resolveReportTypesPath(workspaceId);
        verify(apiService).sendGetArrayAsyncJSON(expectedUri, ReportType.class);
        verifyNoMoreInteractions(workspaceService, uriService, apiService);
    }
}
