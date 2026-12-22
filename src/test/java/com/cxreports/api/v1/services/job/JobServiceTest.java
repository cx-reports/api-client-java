package com.cxreports.api.v1.services.job;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.exceptions.ApiException;
import com.cxreports.api.v1.models.*;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class JobServiceTest {

    private IWorkspaceService workspaceService;
    private IApiService apiService;
    private IUriService uriService;
    private JobService jobService;

    private final URI dummyUri = URI.create("http://localhost/test");

    @BeforeEach
    void setUp() {
        workspaceService = mock(IWorkspaceService.class);
        apiService = mock(IApiService.class);
        uriService = mock(IUriService.class);

        jobService = new JobService(workspaceService, apiService, uriService);
    }

    @Test
    void getJobs_ShouldResolveWorkspaceAndGetJobs() throws Exception {
        WorkspaceKey wk = new WorkspaceKey("ws123");

        when(workspaceService.getWorkspaceId(wk)).thenReturn("ws123");
        when(uriService.resolveJobsPath("ws123")).thenReturn(dummyUri);

        Job[] expected =
                { new Job(1, "Job1", "desc", "code", true, true, null) };

        when(apiService.sendGetArrayAsyncJSON(dummyUri, Job.class))
                .thenReturn(CompletableFuture.completedFuture(expected));

        Job[] result = jobService.getJobs(wk).join();

        assertArrayEquals(expected, result);
    }

    @Test
    void startNewJobRun_ShouldResolveIdsAndPost() throws Exception {
        WorkspaceKey wk = new WorkspaceKey("ws123");
        JobKey jk = new JobKey(1, "code123");

        JobParams params = new JobParams(wk, jk);

        when(workspaceService.getWorkspaceId(wk)).thenReturn("ws123");
        when(uriService.resolveJobRunsPath("ws123", "1"))
                .thenReturn(dummyUri);

        JobRun expected = new JobRun(123);

        when(apiService.sendPostAsyncJSON(
                eq(dummyUri),
                any(JobRunRequest.class),
                eq(JobRun.class)))
                .thenReturn(CompletableFuture.completedFuture(expected));

        JobRun result =
                jobService.startNewJobRun(params,
                                new JobRunRequest(null, null))
                        .join();

        assertEquals(expected, result);
    }

    @Test
    void getJobRunStatus_ShouldResolveIdsAndGet() throws Exception {
        WorkspaceKey wk = new WorkspaceKey("ws123");
        JobKey jk = new JobKey(1, "code123");
        JobParams params = new JobParams(wk, jk, 123);

        when(workspaceService.getWorkspaceId(wk)).thenReturn("ws123");
        when(uriService.resolveJobRunStatusPath("ws123", "1", 123))
                .thenReturn(dummyUri);

        JobRunStatus expected =
                new JobRunStatus(true, 10, null);

        when(apiService.sendGetAsyncJSON(dummyUri, JobRunStatus.class))
                .thenReturn(CompletableFuture.completedFuture(expected));

        JobRunStatus result =
                jobService.getJobRunStatus(params).join();

        assertEquals(expected, result);
    }

    @Test
    void generateReviewDocument_ShouldResolveIdsAndPost() throws Exception {
        WorkspaceKey wk = new WorkspaceKey("ws123");
        JobKey jk = new JobKey(1, "code123");
        JobParams params = new JobParams(wk, jk, 123);

        when(workspaceService.getWorkspaceId(wk)).thenReturn("ws123");
        when(uriService.resolveJobReviewDocumentPath("ws123", "1", 123))
                .thenReturn(dummyUri);

        AsyncReportGenerationResponse expected =
                new AsyncReportGenerationResponse(999);

        when(apiService.sendPostAsyncJSON(
                eq(dummyUri),
                isNull(),
                eq(AsyncReportGenerationResponse.class)))
                .thenReturn(CompletableFuture.completedFuture(expected));

        AsyncReportGenerationResponse result =
                jobService.generateReviewDocument(params).join();

        assertEquals(expected, result);
    }

    @Test
    void deliver_ShouldResolveIdsAndPostEntryIds() throws Exception {
        WorkspaceKey wk = new WorkspaceKey("ws123");
        JobKey jk = new JobKey(1, "code123");
        JobParams params = new JobParams(wk, jk, 123);

        when(workspaceService.getWorkspaceId(wk)).thenReturn("ws123");
        when(uriService.resolveJobDeliveryPath("ws123", "1", 123))
                .thenReturn(dummyUri);

        JobRunDeliverResult expected =
                new JobRunDeliverResult(2, 2, 2, 0, 0, null, null);

        when(apiService.sendPostAsyncJSON(
                dummyUri,
                Map.of("entryIds", List.of(4, 5)),
                JobRunDeliverResult.class))
                .thenReturn(CompletableFuture.completedFuture(expected));

        JobRunDeliverResult result =
                jobService.deliver(params, List.of(4, 5)).join();

        assertSame(expected, result);
    }

    @Test
    void getJobId_ShouldReturnIdIfPresent() {
        JobKey jk = new JobKey(123, "code123");
        assertEquals("123", jobService.getJobId(jk));
    }

    @Test
    void getJobId_ShouldReturnCodeIfIdNull() {
        JobKey jk = new JobKey(null, "code123");
        assertEquals("code123", jobService.getJobId(jk));
    }

    @Test
    void getJobId_ShouldThrowIfJobKeyNull() {
        ApiException ex = assertThrows(ApiException.class,
                () -> jobService.getJobId(null));
        assertEquals("Invalid job identification. Missing job id and code.", ex.getMessage());
    }
}
