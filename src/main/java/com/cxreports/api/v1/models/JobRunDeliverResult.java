package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * What a delivery request queued and what it skipped.
 */
public class JobRunDeliverResult {
    private final Integer entries;
    private final Integer queued;
    private final Integer deliveriesQueued;
    private final Integer inProgress;
    private final Integer delivered;
    private final JobRunDeliverSkipped skipped;
    private final String message;

    @JsonCreator
    public JobRunDeliverResult(
            @JsonProperty("entries") Integer entries,
            @JsonProperty("queued") Integer queued,
            @JsonProperty("deliveriesQueued") Integer deliveriesQueued,
            @JsonProperty("inProgress") Integer inProgress,
            @JsonProperty("delivered") Integer delivered,
            @JsonProperty("skipped") JobRunDeliverSkipped skipped,
            @JsonProperty("message") String message) {
        this.entries = entries;
        this.queued = queued;
        this.deliveriesQueued = deliveriesQueued;
        this.inProgress = inProgress;
        this.delivered = delivered;
        this.skipped = skipped;
        this.message = message;
    }

    /** Number of entries looked at. */
    @JsonProperty("entries")
    public Integer getEntries() {
        return entries;
    }

    /** Number of entries with at least one delivery queued by this request. */
    @JsonProperty("queued")
    public Integer getQueued() {
        return queued;
    }

    /** Number of deliveries queued by this request. An entry can have several. */
    @JsonProperty("deliveriesQueued")
    public Integer getDeliveriesQueued() {
        return deliveriesQueued;
    }

    @JsonProperty("inProgress")
    public Integer getInProgress() {
        return inProgress;
    }

    /** Number of entries with nothing left to send. */
    @JsonProperty("delivered")
    public Integer getDelivered() {
        return delivered;
    }

    @JsonProperty("skipped")
    public JobRunDeliverSkipped getSkipped() {
        return skipped;
    }

    /** Explains why nothing was queued. Null when something was. */
    @JsonProperty("message")
    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "JobRunDeliverResult{" +
                "entries=" + entries +
                ", queued=" + queued +
                ", deliveriesQueued=" + deliveriesQueued +
                ", inProgress=" + inProgress +
                ", delivered=" + delivered +
                ", skipped=" + skipped +
                ", message='" + message + '\'' +
                '}';
    }
}
