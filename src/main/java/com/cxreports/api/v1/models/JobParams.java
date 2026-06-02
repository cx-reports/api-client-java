package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class JobParams {
    private final WorkspaceKey workspaceKey;
    private final JobKey jobIdOrCode;
    private final Integer jobRunId;

    @JsonCreator
    public JobParams(
            @JsonProperty("workspaceId") WorkspaceKey workspaceKey,
            @JsonProperty("jobIdOrCode") JobKey jobIdOrCode,
            @JsonProperty("jobRunId") Integer jobRunId) {
        if (workspaceKey == null) {
            throw new IllegalArgumentException("WorkspaceKey cannot be null");
        }
        if (jobIdOrCode == null ||( jobIdOrCode.getId() == null && jobIdOrCode.getCode().isBlank())) {
            throw new IllegalArgumentException("JobIdOrCode cannot be null or empty");
        }
        if (jobRunId == null) {
            throw new IllegalArgumentException("JobRunId cannot be null");
        }
        this.workspaceKey = workspaceKey;
        this.jobIdOrCode = jobIdOrCode;
        this.jobRunId = jobRunId;
    }
    @JsonCreator
    public JobParams(
            @JsonProperty("workspaceId") WorkspaceKey workspaceKey,
            @JsonProperty("jobIdOrCode") JobKey jobIdOrCode) {
        if (workspaceKey == null) {
            throw new IllegalArgumentException("WorkspaceKey cannot be null");
        }
        if (jobIdOrCode == null ||( jobIdOrCode.getId() == null && jobIdOrCode.getCode().isBlank())) {
            throw new IllegalArgumentException("JobIdOrCode cannot be null or empty");
        }
        this.workspaceKey = workspaceKey;
        this.jobIdOrCode = jobIdOrCode;
        this.jobRunId = null;
    }

    @JsonProperty("workspaceId")
    public WorkspaceKey getWorkspaceKey() {
        return workspaceKey;
    }

    @JsonProperty("jobIdOrCode")
    public JobKey getJobIdOrCode() {
        return jobIdOrCode;
    }

    @JsonProperty("jobRunId")
    public Integer getJobRunId() {
        return jobRunId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JobParams jobParams = (JobParams) o;
        return Objects.equals(workspaceKey, jobParams.workspaceKey) &&
                Objects.equals(jobIdOrCode, jobParams.jobIdOrCode) &&
                Objects.equals(jobRunId, jobParams.jobRunId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(workspaceKey, jobIdOrCode, jobRunId);
    }

    @Override
    public String toString() {
        return "JobParams{" +
                "workspaceKey=" + workspaceKey +
                ", jobIdOrCode='" + jobIdOrCode + '\'' +
                ", jobRunId=" + jobRunId +
                '}';
    }
}