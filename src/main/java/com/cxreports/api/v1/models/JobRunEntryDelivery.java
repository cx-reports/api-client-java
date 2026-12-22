package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class JobRunEntryDelivery {
    private final String type;
    private final String status;
    private final String message;

    @JsonCreator
    public JobRunEntryDelivery(
            @JsonProperty("type") String type,
            @JsonProperty("status") String status,
            @JsonProperty("message") String message) {
        this.type = type;
        this.status = status;
        this.message = message;
    }

    /** For example email, google-drive, sharepoint, folder, s3 or sftp. */
    @JsonProperty("type")
    public String getType() {
        return type;
    }

    /** One of queued, sending, delivered, failed, cancelled. */
    @JsonProperty("status")
    public String getStatus() {
        return status;
    }

    /** May be null. */
    @JsonProperty("message")
    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "JobRunEntryDelivery{" +
                "type='" + type + '\'' +
                ", status='" + status + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
