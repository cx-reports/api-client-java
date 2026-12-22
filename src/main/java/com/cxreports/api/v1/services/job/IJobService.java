package com.cxreports.api.v1.services.job;

import com.cxreports.api.v1.models.*;

import java.net.URISyntaxException;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface IJobService {
    CompletableFuture<Job[]> getJobs(WorkspaceKey workspaceKey) throws URISyntaxException;
    CompletableFuture<JobRun> startNewJobRun(JobParams params, JobRunRequest request) throws URISyntaxException;
    CompletableFuture<JobRunStatus> getJobRunStatus(JobParams params) throws URISyntaxException;
    CompletableFuture<AsyncReportGenerationResponse> generateReviewDocument(JobParams params) throws URISyntaxException;
    CompletableFuture<JobRunEntries> getJobRunEntries(JobParams params, List<String> status, List<String> failure, Integer offset, Integer limit) throws URISyntaxException;
    CompletableFuture<Void> cancelJobRun(JobParams params) throws URISyntaxException;
    CompletableFuture<JobRunDeliverResult> deliver(JobParams params, List<Integer> entryIds) throws URISyntaxException;

    String getJobId(JobKey jobKey);
}
