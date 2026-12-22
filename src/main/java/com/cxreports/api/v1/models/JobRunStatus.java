package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class JobRunStatus {
    private final Boolean finished;
    private final Boolean cancelled;
    private final Integer entries;
    private final JobRunEntriesStatus jobRunEntriesStatus;

    public JobRunStatus(Boolean finished, Integer entries, JobRunEntriesStatus jobRunEntriesStatus) {
        this(finished, null, entries, jobRunEntriesStatus);
    }

    @JsonCreator
    public JobRunStatus(
            @JsonProperty("finished") Boolean finished,
            @JsonProperty("cancelled") Boolean cancelled,
            @JsonProperty("entries") Integer entries,
            @JsonProperty("status") JobRunEntriesStatus jobRunEntriesStatus) {
        this.finished = finished;
        this.cancelled = cancelled;
        this.entries = entries;
        this.jobRunEntriesStatus = jobRunEntriesStatus;
    }

    /** Also true for a cancelled run, and for a new run until its first entries are created. */
    @JsonProperty("finished")
    public Boolean getFinished() {
        return finished;
    }

    /** Null when the server is older than 1.29.0. */
    @JsonProperty("cancelled")
    public Boolean getCancelled() {
        return cancelled;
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
                Objects.equals(cancelled, that.cancelled) &&
                Objects.equals(entries, that.entries) &&
                Objects.equals(jobRunEntriesStatus, that.jobRunEntriesStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(finished, cancelled, entries, jobRunEntriesStatus);
    }

    @Override
    public String toString() {
        return "JobRunStatus{" +
                "finished=" + finished +
                ", cancelled=" + cancelled +
                ", entries=" + entries +
                ", status=" + jobRunEntriesStatus +
                '}';
    }
}