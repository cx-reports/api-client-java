package com.cxreports.api.v1.services.export;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.*;
import com.cxreports.api.v1.services.report.IReportService;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.URI;
import java.net.http.HttpResponse;
import java.time.OffsetDateTime;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExportServiceTest {

    @Mock private IWorkspaceService workspaceService;
    @Mock private IApiService apiService;
    @Mock private IUriService uriService;
    @Mock private IReportService reportService;

    private ExportService service;

    @BeforeEach
    void setup() {
        service = new ExportService(workspaceService, apiService, uriService, reportService, "UTC");
    }

    @Test
    void downloadPdf_ShouldCallApiWithResolvedUrl() throws Exception {

        ReportParams params = mock(ReportParams.class);
        URI uri = new URI("https://pdf");
        HttpResponse<byte[]> response = mock(HttpResponse.class);

        when(reportService.getReportPdfDownloadUrlWithQuery(params)).thenReturn(uri);
        when(apiService.sendGetAsyncDocument(uri))
                .thenReturn(CompletableFuture.completedFuture(response));

        HttpResponse<byte[]> result = service.downloadPdf(params).join();

        assertEquals(response, result);

        verify(reportService).getReportPdfDownloadUrlWithQuery(params);
        verify(apiService).sendGetAsyncDocument(uri);
        verifyNoMoreInteractions(reportService, apiService);
        verifyNoInteractions(uriService, workspaceService);
    }

    @Test
    void exportDocument_ShouldCallPostDocument() throws Exception {

        WorkspaceKey workspaceKey = new WorkspaceKey("ws-1");
        ReportKey reportKey = new ReportKey(1);
        ReportParams params = new ReportParams(workspaceKey, reportKey, null);
        ObjectNode body = JsonNodeFactory.instance.objectNode().put("timezone", "UTC");

        URI uri = new URI("https://pdf-export");
        HttpResponse<byte[]> response = mock(HttpResponse.class);

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn("ws-1");
        when(reportService.getReportId(reportKey)).thenReturn("1");
        when(uriService.resolvePdfPath("ws-1", "1")).thenReturn(uri);
        when(apiService.sendPostAsyncDocument(uri, body))
                .thenReturn(CompletableFuture.completedFuture(response));

        HttpResponse<byte[]> result = service.exportDocument(params).join();

        assertEquals(response, result);

        verify(reportService).getReportId(reportKey);
        verify(apiService).sendPostAsyncDocument(uri, body);
        verifyNoMoreInteractions(reportService, apiService);
    }

    @Test
    void exportDocumentAsync_ShouldResolveWorkspace_AndReportId() throws Exception {

        WorkspaceKey workspaceKey = mock(WorkspaceKey.class);
        ReportKey reportKey = mock(ReportKey.class);
        ExportParams exportParams = mock(ExportParams.class);

        String workspaceId = "ws-1";
        String reportId = "r-1";

        URI uri = new URI("https://export");
        AsyncExportResponse response = new AsyncExportResponse();
        response.setTemporaryFileId(10);
        response.setMessage("Started");

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn(workspaceId);
        when(reportService.getReportId(reportKey)).thenReturn(reportId);
        when(uriService.resolveExportPath(workspaceId, reportId)).thenReturn(uri);
        when(apiService.sendPostAsyncJSON(uri, exportParams, AsyncExportResponse.class))
                .thenReturn(CompletableFuture.completedFuture(response));

        AsyncExportResponse result =
                service.exportDocumentAsync(workspaceKey, reportKey, exportParams).join();

        assertEquals(10, result.getTemporaryFileId());
        assertEquals("Started", result.getMessage());

        verify(workspaceService).getWorkspaceId(workspaceKey);
        verify(reportService).getReportId(reportKey);
        verify(uriService).resolveExportPath(workspaceId, reportId);
        verify(apiService).sendPostAsyncJSON(uri, exportParams, AsyncExportResponse.class);
    }

    @Test
    void getExportStatus_ShouldResolveWorkspace_AndCallApi() throws Exception {

        WorkspaceKey workspaceKey = mock(WorkspaceKey.class);
        String workspaceId = "ws-2";
        int tempFileId = 77;

        URI uri = new URI("https://status");

        ReportExportStatusResponse response = new ReportExportStatusResponse();
        response.setId(77);
        response.setStatus("COMPLETED");
        response.setReady(true);
        response.setExpiryTime(OffsetDateTime.now());

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn(workspaceId);
        when(uriService.resolveExportStatusPath(workspaceId, tempFileId)).thenReturn(uri);
        when(apiService.sendGetAsyncJSON(uri, ReportExportStatusResponse.class))
                .thenReturn(CompletableFuture.completedFuture(response));

        ReportExportStatusResponse result =
                service.getExportStatus(workspaceKey, tempFileId).join();

        assertEquals(77, result.getId());
        assertTrue(result.isReady());

        verify(workspaceService).getWorkspaceId(workspaceKey);
        verify(uriService).resolveExportStatusPath(workspaceId, tempFileId);
        verify(apiService).sendGetAsyncJSON(uri, ReportExportStatusResponse.class);
    }

    @Test
    void downloadCompletedFile_ShouldResolveWorkspace_AndCallApi() throws Exception {

        WorkspaceKey workspaceKey = mock(WorkspaceKey.class);
        String workspaceId = "ws-3";
        int tempFileId = 99;

        URI uri = new URI("https://download");
        HttpResponse<byte[]> response = mock(HttpResponse.class);

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn(workspaceId);
        when(uriService.resolveExportContentDownloadPath(workspaceId, tempFileId))
                .thenReturn(uri);
        when(apiService.sendGetAsyncDocument(uri))
                .thenReturn(CompletableFuture.completedFuture(response));

        HttpResponse<byte[]> result =
                service.downloadCompletedFile(workspaceKey, tempFileId).join();

        assertEquals(response, result);

        verify(workspaceService).getWorkspaceId(workspaceKey);
        verify(uriService).resolveExportContentDownloadPath(workspaceId, tempFileId);
        verify(apiService).sendGetAsyncDocument(uri);
    }
}
