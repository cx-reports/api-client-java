package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class JobRunEntry {
    private final Integer id;
    private final String name;
    private final String status;
    private final String failure;
    private final List<JobRunEntryDelivery> deliveries;

    @JsonCreator
    public JobRunEntry(
            @JsonProperty("id") Integer id,
            @JsonProperty("name") String name,
            @JsonProperty("status") String status,
            @JsonProperty("failure") String failure,
            @JsonProperty("deliveries") List<JobRunEntryDelivery> deliveries) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.failure = failure;
        this.deliveries = deliveries;
    }

    @JsonProperty("id")
    public Integer getId() {
        return id;
    }

    /** May be null. */
    @JsonProperty("name")
    public String getName() {
        return name;
    }

    /** One of queued, review, completed, failed, cancelled, expired. */
    @JsonProperty("status")
    public String getStatus() {
        return status;
    }

    /** One of generation, delivery, partial-delivery. Null unless the status is failed. */
    @JsonProperty("failure")
    public String getFailure() {
        return failure;
    }

    @JsonProperty("deliveries")
    public List<JobRunEntryDelivery> getDeliveries() {
        return deliveries;
    }

    @Override
    public String toString() {
        return "JobRunEntry{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", failure='" + failure + '\'' +
                ", deliveries=" + deliveries +
                '}';
    }
}
