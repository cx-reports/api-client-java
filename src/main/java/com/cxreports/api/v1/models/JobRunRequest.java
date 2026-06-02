package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Objects;

public class JobRunRequest {
    private final JsonNode params;
    private final JsonNode data;

    @JsonCreator
    public JobRunRequest(
            @JsonProperty("params") JsonNode params,
            @JsonProperty("data") JsonNode data) {
        this.params = params;
        this.data = data;
    }

    @JsonProperty("params")
    public JsonNode getParams() {
        return params;
    }

    @JsonProperty("data")
    public JsonNode getData() {
        return data;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JobRunRequest that = (JobRunRequest) o;
        return Objects.equals(params, that.params) &&
                Objects.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(params, data);
    }

    @Override
    public String toString() {
        return "JobRunRequest{" +
                "params=" + params +
                ", data=" + data +
                '}';
    }
}