package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.Objects;

public class Job {
    private final Integer id;
    private final String name;
    private final String description;
    private final String code;
    private final Boolean reviewRequired;
    private final Boolean isActive;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSXXX")
    private final OffsetDateTime lastRunTime;

    @JsonCreator
    public Job(
            @JsonProperty("id") Integer id,
            @JsonProperty("name") String name,
            @JsonProperty("description") String description,
            @JsonProperty("code") String code,
            @JsonProperty("reviewRequired") Boolean reviewRequired,
            @JsonProperty("isActive") Boolean isActive,
            @JsonProperty("lastRunTime") OffsetDateTime lastRunTime) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.code = code;
        this.reviewRequired = reviewRequired;
        this.isActive = isActive;
        this.lastRunTime = lastRunTime;
    }

    @JsonProperty("id")
    public Integer getId() {
        return id;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @JsonProperty("description")
    public String getDescription() {
        return description;
    }

    @JsonProperty("code")
    public String getCode() {
        return code;
    }

    @JsonProperty("reviewRequired")
    public Boolean getReviewRequired() {
        return reviewRequired;
    }

    @JsonProperty("isActive")
    public Boolean getIsActive() {
        return isActive;
    }

    @JsonProperty("lastRunTime")
    public OffsetDateTime getLastRunTime() {
        return lastRunTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Job job = (Job) o;
        return Objects.equals(id, job.id) &&
                Objects.equals(name, job.name) &&
                Objects.equals(description, job.description) &&
                Objects.equals(code, job.code) &&
                Objects.equals(reviewRequired, job.reviewRequired) &&
                Objects.equals(isActive, job.isActive) &&
                Objects.equals(lastRunTime, job.lastRunTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, code, reviewRequired, isActive, lastRunTime);
    }

    @Override
    public String toString() {
        return "Job{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", code='" + code + '\'' +
                ", reviewRequired=" + reviewRequired +
                ", isActive=" + isActive +
                ", lastRunTime=" + lastRunTime +
                '}';
    }
}