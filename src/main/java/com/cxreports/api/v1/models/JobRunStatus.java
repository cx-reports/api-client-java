package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class JobRunStatus {
    private final Boolean finished;
    private final Integer entries;
    private final JobRunEntriesStatus jobRunEntriesStatus;

    @JsonCreator
    public JobRunStatus(
            @JsonProperty("finished") Boolean finished,
            @JsonProperty("entries") Integer entries,
            @JsonProperty("status") JobRunEntriesStatus jobRunEntriesStatus) {
        this.finished = finished;
        this.entries = entries;
        this.jobRunEntriesStatus = jobRunEntriesStatus;
    }

    @JsonProperty("finished")
    public Boolean getFinished() {
        return finished;
    }

    @JsonProperty("entries")
    public Integer getEntries() {
        return entries;
    }

    @JsonProperty("status")
    public JobRunEntriesStatus getStatus() {
        return jobRunEntriesStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JobRunStatus that = (JobRunStatus) o;
        return Objects.equals(finished, that.finished) &&
                Objects.equals(entries, that.entries) &&
                Objects.equals(jobRunEntriesStatus, that.jobRunEntriesStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(finished, entries, jobRunEntriesStatus);
    }

    @Override
    public String toString() {
        return "JobRunStatus{" +
                "finished=" + finished +
                ", entries=" + entries +
                ", status=" + jobRunEntriesStatus +
                '}';
    }
}