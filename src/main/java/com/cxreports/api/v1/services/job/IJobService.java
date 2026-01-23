package com.cxreports.api.v1.services.job;

import com.cxreports.api.v1.models.*;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public interface IJobService {
    CompletableFuture<Job[]> getJobs(WorkspaceKey workspaceKey) throws URISyntaxException;
    CompletableFuture<JobRun> startNewJobRun(JobParams params, JobRunRequest request) throws URISyntaxException;
    CompletableFuture<JobRunStatus> getJobRunStatus(JobParams params) throws URISyntaxException;
    CompletableFuture<AsyncReportGenerationResponse> generateReviewDocument(JobParams params) throws URISyntaxException;
    CompletableFuture<Boolean> deliver(JobParams params) throws URISyntaxException;

    String getJobId(JobKey jobKey);
}
