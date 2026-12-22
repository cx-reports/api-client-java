package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class JobRunRequest {
    private final JsonNode params;
    private final JsonNode data;
    private final String idempotencyKey;

    public JobRunRequest(JsonNode params, JsonNode data) {
        this(params, data, null);
    }

    @JsonCreator
    public JobRunRequest(
            @JsonProperty("params") JsonNode params,
            @JsonProperty("data") JsonNode data,
            @JsonProperty("idempotencyKey") String idempotencyKey) {
        this.params = params;
        this.data = data;
        this.idempotencyKey = idempotencyKey;
    }

    @JsonProperty("params")
    public JsonNode getParams() {
        return params;
    }

    @JsonProperty("data")
    public JsonNode getData() {
        return data;
    }

    /**
     * Key of at most 255 characters that makes the request safe to repeat. When a run of the same job was already
     * started with this key, its id is returned and no new run starts.
     */
    @JsonProperty("idempotencyKey")
    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JobRunRequest that = (JobRunRequest) o;
        return Objects.equals(params, that.params) &&
                Objects.equals(data, that.data) &&
                Objects.equals(idempotencyKey, that.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return Objects.hash(params, data, idempotencyKey);
    }

    @Override
    public String toString() {
        return "JobRunRequest{" +
                "params=" + params +
                ", data=" + data +
                ", idempotencyKey='" + idempotencyKey + '\'' +
                '}';
    }
}