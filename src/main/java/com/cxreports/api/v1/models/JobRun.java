package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class JobRun {
    private final Integer jobRunId;

    @JsonCreator
    public JobRun(@JsonProperty("jobRunId") Integer jobRunId) {
        this.jobRunId = jobRunId;
    }

    @JsonProperty("jobRunId")
    public Integer getJobRunId() {
        return jobRunId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JobRun jobRun = (JobRun) o;
        return Objects.equals(jobRunId, jobRun.jobRunId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobRunId);
    }

    @Override
    public String toString() {
        return "JobRun{" +
                "jobRunId=" + jobRunId +
                '}';
    }
}