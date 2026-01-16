package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public  class JobRunEntriesStatus {
    private final Integer queued;
    private final Integer review;
    private final Integer completed;
    private final Integer errors;

    @JsonCreator
    public JobRunEntriesStatus(
            @JsonProperty("queued") Integer queued,
            @JsonProperty("review") Integer review,
            @JsonProperty("completed") Integer completed,
            @JsonProperty("errors") Integer errors) {
        this.queued = queued;
        this.review = review;
        this.completed = completed;
        this.errors = errors;
    }

    @JsonProperty("queued")
    public Integer getQueued() {
        return queued;
    }

    @JsonProperty("review")
    public Integer getReview() {
        return review;
    }

    @JsonProperty("completed")
    public Integer getCompleted() {
        return completed;
    }

    @JsonProperty("errors")
    public Integer getErrors() {
        return errors;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JobRunEntriesStatus jobRunEntriesStatus = (JobRunEntriesStatus) o;
        return Objects.equals(queued, jobRunEntriesStatus.queued) &&
                Objects.equals(review, jobRunEntriesStatus.review) &&
                Objects.equals(completed, jobRunEntriesStatus.completed) &&
                Objects.equals(errors, jobRunEntriesStatus.errors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(queued, review, completed, errors);
    }

    @Override
    public String toString() {
        return "Status{" +
                "queued=" + queued +
                ", review=" + review +
                ", completed=" + completed +
                ", errors=" + errors +
                '}';
    }
}