package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class AsyncReportGenerationResponse {
    private final Integer temporaryFileId;

    @JsonCreator
    public AsyncReportGenerationResponse(@JsonProperty("temporaryFileId") Integer temporaryFileId) {
        this.temporaryFileId = temporaryFileId;
    }

    @JsonProperty("temporaryFileId")
    public Integer getTemporaryFileId() {
        return temporaryFileId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AsyncReportGenerationResponse that = (AsyncReportGenerationResponse) o;
        return Objects.equals(temporaryFileId, that.temporaryFileId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(temporaryFileId);
    }

    @Override
    public String toString() {
        return "AsyncReportGenerationResponse{" +
                "temporaryFileId=" + temporaryFileId +
                '}';
    }
}