package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Number of entries that could not be delivered, by reason.
 */
public class JobRunDeliverSkipped {
    private final Integer generationFailed;
    private final Integer generating;
    private final Integer documentsRemoved;
    private final Integer cancelled;

    @JsonCreator
    public JobRunDeliverSkipped(
            @JsonProperty("generationFailed") Integer generationFailed,
            @JsonProperty("generating") Integer generating,
            @JsonProperty("documentsRemoved") Integer documentsRemoved,
            @JsonProperty("cancelled") Integer cancelled) {
        this.generationFailed = generationFailed;
        this.generating = generating;
        this.documentsRemoved = documentsRemoved;
        this.cancelled = cancelled;
    }

    @JsonProperty("generationFailed")
    public Integer getGenerationFailed() {
        return generationFailed;
    }

    @JsonProperty("generating")
    public Integer getGenerating() {
        return generating;
    }

    @JsonProperty("documentsRemoved")
    public Integer getDocumentsRemoved() {
        return documentsRemoved;
    }

    @JsonProperty("cancelled")
    public Integer getCancelled() {
        return cancelled;
    }

    @Override
    public String toString() {
        return "JobRunDeliverSkipped{" +
                "generationFailed=" + generationFailed +
                ", generating=" + generating +
                ", documentsRemoved=" + documentsRemoved +
                ", cancelled=" + cancelled +
                '}';
    }
}
