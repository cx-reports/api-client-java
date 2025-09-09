package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportQueryParams {

    private final JsonNode params;
    private final JsonNode data;
    private final Integer tempDataId;
    private final String nonce;
    private final String timezone;

    @JsonCreator
    public ReportQueryParams(@JsonProperty("nonce") String nonce, @JsonProperty("params") JsonNode params, @JsonProperty("data") JsonNode data, @JsonProperty("tempDataId") Integer tempDataId, @JsonProperty("timezone") String timezone) {
        this.params = params;
        this.data = data;
        this.tempDataId = tempDataId;
        this.nonce = nonce;
        this.timezone = timezone;
    }

    @JsonCreator
    public ReportQueryParams(@JsonProperty("nonce") String nonce) {
        this.params = null;
        this.data = null;
        this.tempDataId = null;
        this.nonce = nonce;
        this.timezone = null;
    }
    @JsonCreator
    public ReportQueryParams(@JsonProperty("nonce") String nonce, @JsonProperty("params") JsonNode params) {
        this.params = params;
        this.data = null;
        this.tempDataId = null;
        this.nonce = nonce;
        this.timezone = null;
    }

    @JsonCreator
    public ReportQueryParams(@JsonProperty("nonce") String nonce, @JsonProperty("params") JsonNode params,@JsonProperty("data") JsonNode data) {
        this.params = params;
        this.data = data;
        this.tempDataId = null;
        this.nonce = nonce;
        this.timezone = null;
    }
    @JsonCreator
    public ReportQueryParams(@JsonProperty("nonce") String nonce, @JsonProperty("params") JsonNode params, @JsonProperty("tempDataId") Integer tempDataId) {
        this.params = params;
        this.data = null;
        this.tempDataId = tempDataId;
        this.nonce = nonce;
        this.timezone = null;
    }

    @JsonCreator
    public ReportQueryParams( @JsonProperty("params") JsonNode params, @JsonProperty("tempDataId") Integer tempDataId) {
        this.params = params;
        this.data = null;
        this.tempDataId = tempDataId;
        this.timezone = null;
        this.nonce = null;
    }

    @JsonProperty("params")
    public JsonNode getParams() {
        return params;
    }

    @JsonProperty("data")
    public JsonNode getData() {
        return data;
    }

    @JsonProperty("tempDataId")
    public Integer getTempDataId() {
        return tempDataId;
    }

    @JsonProperty("nonce")
    public String getNonce() {
        return nonce;
    }

    @JsonProperty("timezone")
    public String getTimezone() {
        return timezone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReportQueryParams that = (ReportQueryParams) o;
        return Objects.equals(params, that.params) && Objects.equals(data, that.data) && Objects.equals(tempDataId, that.tempDataId) && Objects.equals(nonce, that.nonce) && Objects.equals(timezone, that.timezone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(params, data, tempDataId, nonce, timezone);
    }

    @Override
    public String toString() {
        return "ReportQueryParams{" + "params=" + params + ", data=" + data + ", tempDataId=" + tempDataId + ", nonce='" + nonce + '\'' + ", timezone='" + timezone + '\'' + '}';
    }
}
