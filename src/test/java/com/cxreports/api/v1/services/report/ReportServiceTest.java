package com.cxreports.api.v1.services.report;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.exceptions.ApiException;
import com.cxreports.api.v1.models.*;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.mockito.ArgumentCaptor;

import java.net.URI;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReportServiceTest {

    @Mock
    private IWorkspaceService workspaceService;

    @Mock
    private IApiService apiService;

    @Mock
    private IUriService uriService;

    private ReportService service;

    private static final String DEFAULT_TIMEZONE = "UTC";

    @BeforeEach
    void setup() {
        service = new ReportService(workspaceService, apiService, uriService, DEFAULT_TIMEZONE);
    }

    @Test
    void getReportsAsync_ShouldCallApiWithResolvedUri() throws Exception {

        String workspaceId = "123";
        URI expectedUri = new URI("https://api/reports/123");

        Report[] expected = new Report[]{ mock(Report.class) };

        when(uriService.resolveReportsPath(workspaceId)).thenReturn(expectedUri);
        when(apiService.sendGetArrayAsyncJSON(expectedUri, Report.class))
                .thenReturn(CompletableFuture.completedFuture(expected));

        Report[] result = service
                .getReportsAsync(workspaceId, null)
                .join();

        assertArrayEquals(expected, result);

        verify(uriService).resolveReportsPath(workspaceId);
        verify(apiService).sendGetArrayAsyncJSON(expectedUri, Report.class);
        verifyNoMoreInteractions(uriService, apiService);
        verifyNoInteractions(workspaceService);
    }

    @Test
    void getReportsAsync_ShouldPassTypeFilter_WhenTypeProvided() throws Exception {

        String workspaceId = "123";
        URI expectedUri = new URI("https://api/reports/123?type=invoice");

        Report[] expected = new Report[]{ mock(Report.class) };

        @SuppressWarnings("unchecked")
        ArgumentCaptor<Map<String, Object>> queryCaptor = ArgumentCaptor.forClass(Map.class);

        when(uriService.resolveReportsPath(eq(workspaceId), any()))
                .thenReturn(expectedUri);
        when(apiService.sendGetArrayAsyncJSON(expectedUri, Report.class))
                .thenReturn(CompletableFuture.completedFuture(expected));

        Report[] result = service.getReportsAsync(workspaceId, "invoice").join();

        assertArrayEquals(expected, result);

        verify(uriService).resolveReportsPath(eq(workspaceId), queryCaptor.capture());
        assertEquals("invoice", queryCaptor.getValue().get("type"));
        verify(apiService).sendGetArrayAsyncJSON(expectedUri, Report.class);
        verifyNoMoreInteractions(uriService, apiService);
        verifyNoInteractions(workspaceService);
    }

    @Test
    void getReportPagesAsync_ShouldCallApiWithResolvedUri() throws Exception {

        String workspaceId = "123";
        String reportId = "SALES";
        URI expectedUri = new URI("https://api/reports/123/SALES/pages");

        ReportPage[] expected = new ReportPage[]{ mock(ReportPage.class) };

        when(uriService.resolveReportPagesPath(workspaceId, reportId)).thenReturn(expectedUri);
        when(apiService.sendGetArrayAsyncJSON(expectedUri, ReportPage.class))
                .thenReturn(CompletableFuture.completedFuture(expected));

        ReportPage[] result = service.getReportPagesAsync(workspaceId, reportId).join();

        assertArrayEquals(expected, result);

        verify(uriService).resolveReportPagesPath(workspaceId, reportId);
        verify(apiService).sendGetArrayAsyncJSON(expectedUri, ReportPage.class);
        verifyNoMoreInteractions(uriService, apiService);
        verifyNoInteractions(workspaceService);
    }

    @Test
    void getReportPreviewUrl_ShouldResolveWorkspace_ReportId_AndQuery() throws Exception {

        WorkspaceKey workspaceKey = mock(WorkspaceKey.class);
        ReportKey reportKey = new ReportKey(10, null);
        ReportQueryParams queryParams = mock(ReportQueryParams.class);

        ReportParams params = new ReportParams(workspaceKey, reportKey, queryParams);

        String workspaceId = "ws-1";
        URI expectedUri = new URI("https://preview");

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn(workspaceId);
        when(uriService.resolvePreviewPath(eq(workspaceId), eq("10"), any()))
                .thenReturn(expectedUri);

        URI result = service.getReportPreviewUrl(params);

        assertEquals(expectedUri, result);

        verify(workspaceService).getWorkspaceId(workspaceKey);
        verify(uriService).resolvePreviewPath(eq(workspaceId), eq("10"), any());
        verifyNoMoreInteractions(workspaceService, uriService);
        verifyNoInteractions(apiService);
    }

    @Test
    void getReportPdfDownloadUrl_ShouldResolveWorkspace_AndReportId() throws Exception {

        WorkspaceKey workspaceKey = mock(WorkspaceKey.class);
        ReportKey reportKey = new ReportKey(55, null);

        ReportParams params = new ReportParams(workspaceKey, reportKey, null);

        String workspaceId = "ws-2";
        URI expectedUri = new URI("https://pdf");

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn(workspaceId);
        when(uriService.resolvePdfPath(workspaceId, "55")).thenReturn(expectedUri);

        URI result = service.getReportPdfDownloadUrl(params);

        assertEquals(expectedUri, result);

        verify(workspaceService).getWorkspaceId(workspaceKey);
        verify(uriService).resolvePdfPath(workspaceId, "55");
        verifyNoMoreInteractions(workspaceService, uriService);
        verifyNoInteractions(apiService);
    }

    @Test
    void getReportPdfDownloadUrlWithQuery_ShouldIncludeQuery() throws Exception {

        WorkspaceKey workspaceKey = mock(WorkspaceKey.class);
        ReportKey reportKey = new ReportKey(null, "SALES");
        ReportQueryParams queryParams = mock(ReportQueryParams.class);

        ReportParams params = new ReportParams(workspaceKey, reportKey, queryParams);

        String workspaceId = "ws-3";
        URI expectedUri = new URI("https://pdf-with-query");

        when(workspaceService.getWorkspaceId(workspaceKey)).thenReturn(workspaceId);
        when(uriService.resolvePdfPathWithQuery(eq(workspaceId), eq("SALES"), any()))
                .thenReturn(expectedUri);

        URI result = service.getReportPdfDownloadUrlWithQuery(params);

        assertEquals(expectedUri, result);

        verify(workspaceService).getWorkspaceId(workspaceKey);
        verify(uriService).resolvePdfPathWithQuery(eq(workspaceId), eq("SALES"), any());
        verifyNoMoreInteractions(workspaceService, uriService);
        verifyNoInteractions(apiService);
    }

    @Test
    void getReportId_ShouldReturnId_WhenPresent() {

        ReportKey reportKey = new ReportKey(99, "TYPE");

        String result = service.getReportId(reportKey);

        assertEquals("99", result);
    }

    @Test
    void getReportId_ShouldReturnTypeCode_WhenIdIsNull() {

        ReportKey reportKey = new ReportKey(null, "TYPE_CODE");

        String result = service.getReportId(reportKey);

        assertEquals("TYPE_CODE", result);
    }

    @Test
    void getReportId_ShouldThrow_WhenReportIsNull() {

        ApiException ex = assertThrows(ApiException.class,
                () -> service.getReportId(null));

        assertEquals(
                "Invalid report identification. Missing reportId and reportType.",
                ex.getMessage()
        );
    }

    @Test
    void getReportId_ShouldThrow_WhenBothIdAndTypeNull() {
        ReportKey reportKey = new ReportKey(null, null);

        ApiException ex = assertThrows(ApiException.class,
                () -> service.getReportId(reportKey));

        assertEquals(
                "Invalid report identification. Missing reportId and reportType.",
                ex.getMessage()
        );    }
}
