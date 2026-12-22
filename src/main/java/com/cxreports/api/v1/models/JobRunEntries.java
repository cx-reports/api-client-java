package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * One page of the entries of a job run.
 */
public class JobRunEntries {
    private final Integer total;
    private final List<JobRunEntry> entries;

    @JsonCreator
    public JobRunEntries(
            @JsonProperty("total") Integer total,
            @JsonProperty("entries") List<JobRunEntry> entries) {
        this.total = total;
        this.entries = entries;
    }

    /** Number of entries that match the filter, on all pages. */
    @JsonProperty("total")
    public Integer getTotal() {
        return total;
    }

    @JsonProperty("entries")
    public List<JobRunEntry> getEntries() {
        return entries;
    }

    @Override
    public String toString() {
        return "JobRunEntries{" +
                "total=" + total +
                ", entries=" + entries +
                '}';
    }
}
