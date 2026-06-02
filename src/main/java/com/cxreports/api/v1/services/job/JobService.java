package com.cxreports.api.v1.services.job;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.exceptions.ApiException;
import com.cxreports.api.v1.models.*;
import com.cxreports.api.v1.services.util.uri.IUriService;
import com.cxreports.api.v1.services.workspace.IWorkspaceService;

import java.net.URISyntaxException;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class JobService implements  IJobService{
    private final IWorkspaceService workspaceService;
    private final IApiService apiService;
    private final IUriService uriService;

    public JobService(IWorkspaceService workspaceService, IApiService apiService, IUriService uriService) {
        this.workspaceService = workspaceService;
        this.apiService = apiService;
        this.uriService = uriService;
    }

    @Override
    public CompletableFuture<Job[]> getJobs(WorkspaceKey workspaceKey) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(workspaceKey);
        return apiService.sendGetArrayAsyncJSON(uriService.resolveJobsPath(workspaceId), Job.class);
    }

    @Override
    public CompletableFuture<JobRun> startNewJobRun(JobParams params, JobRunRequest request) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(params.getWorkspaceKey());
        String jobId = getJobId(params.getJobIdOrCode());
        return apiService.sendPostAsyncJSON(uriService.resolveJobRunsPath(workspaceId, jobId),request,  JobRun.class);
    }

    @Override
    public CompletableFuture<JobRunStatus> getJobRunStatus(JobParams params) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(params.getWorkspaceKey());
        String jobId = getJobId(params.getJobIdOrCode());
        Integer runId = params.getJobRunId();
        return apiService.sendGetAsyncJSON(uriService.resolveJobRunStatusPath(workspaceId, jobId, runId), JobRunStatus.class );
    }

    @Override
    public CompletableFuture<AsyncReportGenerationResponse> generateReviewDocument(JobParams params) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(params.getWorkspaceKey());
        String jobId = getJobId(params.getJobIdOrCode());
        Integer runId = params.getJobRunId();
        return apiService.sendPostAsyncJSON(uriService.resolveJobReviewDocumentPath(workspaceId, jobId, runId), null, AsyncReportGenerationResponse.class);

    }

    @Override
    public CompletableFuture<Boolean> deliver(JobParams params) throws URISyntaxException {
        String workspaceId = workspaceService.getWorkspaceId(params.getWorkspaceKey());
        String jobId = getJobId(params.getJobIdOrCode());
        Integer runId = params.getJobRunId();
        return apiService.sendPostAsyncJSON(uriService.resolveJobDeliveryPath(workspaceId, jobId, runId), null, Boolean.class);
    }

    @Override
    public String getJobId(JobKey jobKey) {
        return Optional.ofNullable(jobKey)
                .map(w -> Optional.ofNullable(w.getId())
                        .map(String::valueOf)
                        .orElse(w.getCode()))
                .orElseThrow(() -> new ApiException(
                        "Invalid job identification. Missing job id and code."
                ));
    }
}
