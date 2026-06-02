package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AsyncExportResponse {

    @JsonProperty("temporaryFileId")
    private int temporaryFileId;

    @JsonProperty("message")
    private String message;

    public AsyncExportResponse() {
    }

    public int getTemporaryFileId() {
        return temporaryFileId;
    }

    public void setTemporaryFileId(int temporaryFileId) {
        this.temporaryFileId = temporaryFileId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "AsyncExportResponse{" +
                "temporaryFileId=" + temporaryFileId +
                ", message='" + message + '\'' +
                '}';
    }
}
