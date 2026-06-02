package com.cxreports.api.v1.services.reportTemplate;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.ReportTemplate;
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
class ReportTemplateServiceTest {

    @Mock
    private IWorkspaceService workspaceService;

    @Mock
    private IUriService uriService;

    @Mock
    private IApiService apiService;

    private ReportTemplateService service;

    @BeforeEach
    void setup() {
        service = new ReportTemplateService(workspaceService, uriService, apiService);
    }

    @Test
    void getReportTemplates_ShouldReturnExpectedTemplates() throws URISyntaxException {
        WorkspaceKey workspaceKey = new WorkspaceKey(789);
        String workspaceId = "789";
        URI expectedUri = new URI("https://api.test/ws/789/templates");

        ReportTemplate expected = new ReportTemplate(10, "INVOICE", "Invoice template");
        ReportTemplate[] expectedArray = new ReportTemplate[]{expected};

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn(workspaceId);
        when(uriService.resolveTemplatesPath(workspaceId)).thenReturn(expectedUri);
        when(apiService.sendGetArrayAsyncJSON(expectedUri, ReportTemplate.class))
                .thenReturn(CompletableFuture.completedFuture(expectedArray));

        ReportTemplate[] result = service.getReportTemplates(workspaceKey).join();

        assertArrayEquals(expectedArray, result);

        verify(workspaceService).getWorkspaceId(workspaceKey);
        verify(uriService).resolveTemplatesPath(workspaceId);
        verify(apiService).sendGetArrayAsyncJSON(expectedUri, ReportTemplate.class);
        verifyNoMoreInteractions(workspaceService, uriService, apiService);
    }
}
